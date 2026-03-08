package com.renext.service;

import com.renext.dto.*;
import com.renext.exception.BadRequestException;
import com.renext.exception.ConflictException;
import com.renext.exception.ForbiddenException;
import com.renext.exception.ResourceNotFoundException;
import com.renext.model.*;
import com.renext.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ReRecordService {

    private static final Logger log = LoggerFactory.getLogger(ReRecordService.class);

    @Autowired
    private ReRecordRepository reRecordRepository;

    @Autowired
    private OwnershipRecordRepository ownershipRecordRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ApprovalWorkflowService approvalWorkflowService;

    @Autowired
    private EntityAuditService entityAuditService;

    @Transactional
    public ReRecordDto createReRecord(CreateReRecordRequest request) {
        User currentUser = getCurrentUser();

        if (currentUser.getUserType() != UserType.VRO) {
            throw new ForbiddenException("Only VRO can create RE Records");
        }

        if (reRecordRepository.existsByUniquePropertyIdentifier(request.getUniquePropertyIdentifier())) {
            throw new ConflictException("A property with UPI '" + request.getUniquePropertyIdentifier() + "' already exists");
        }

        ReRecord record = ReRecord.builder()
                .propertyType(request.getPropertyType())
                .uniquePropertyIdentifier(request.getUniquePropertyIdentifier())
                .address(request.getAddress())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .areaSize(request.getAreaSize())
                .areaUnit(request.getAreaUnit() != null ? request.getAreaUnit() : "sqft")
                .village(request.getVillage())
                .mandal(request.getMandal())
                .district(request.getDistrict())
                .state(request.getState())
                .surveyorUserId(request.getSurveyorUserId())
                .surveyorRemarks(request.getSurveyorRemarks())
                .isActive(true)
                .approvalStatus("DRAFT")
                .createdByUserId(currentUser.getId())
                .build();

        ReRecord saved = reRecordRepository.save(record);

        // Create initial ownership record
        OwnershipRecord ownership = OwnershipRecord.builder()
                .reRecordId(saved.getId())
                .ownerUserId(request.getOwnerUserId())
                .ownerName(request.getOwnerName())
                .ownerType(request.getOwnerType())
                .ownershipIssuanceDate(request.getOwnershipIssuanceDate())
                .ownerStatus(request.getOwnerStatus() != null ? request.getOwnerStatus() : "ACTIVE")
                .isCurrent(true)
                .build();

        ownershipRecordRepository.save(ownership);

        // Initialize workflow
        approvalWorkflowService.initializeWorkflow("RE_RECORD", saved.getId(), "RE_REGISTRATION", null);

        // Audit log
        entityAuditService.logAction("RE_RECORD", saved.getId(), currentUser.getId(),
                currentUser.getUsername(), "CREATED", saved.getUniquePropertyIdentifier(), null);

        log.info("RE Record '{}' created by '{}'", saved.getUniquePropertyIdentifier(), currentUser.getUsername());

        ReRecordDto dto = ReRecordDto.fromEntity(saved);
        dto.setCurrentOwnerName(request.getOwnerName());
        return dto;
    }

    @Transactional(readOnly = true)
    public ReRecordDto getReRecord(UUID id) {
        ReRecord record = reRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("RE Record", "id", id));

        ReRecordDto dto = ReRecordDto.fromEntity(record);

        ownershipRecordRepository.findFirstByReRecordIdAndIsCurrentTrue(id)
                .ifPresent(o -> dto.setCurrentOwnerName(o.getOwnerName()));

        WorkflowStatusResponse workflow = approvalWorkflowService.getWorkflow("RE_RECORD", id);
        dto.setCurrentStep(workflow.getCurrentStep());
        dto.setTotalSteps(workflow.getTotalSteps());
        dto.setApprovalStatus(workflow.getOverallStatus());

        return dto;
    }

    @Transactional(readOnly = true)
    public PagedResponse<ReRecordDto> listReRecords(Pageable pageable, String district) {
        Page<ReRecord> page = reRecordRepository.findFiltered(district, pageable);
        Page<ReRecordDto> dtoPage = page.map(r -> {
            ReRecordDto dto = ReRecordDto.fromEntity(r);
            ownershipRecordRepository.findFirstByReRecordIdAndIsCurrentTrue(r.getId())
                    .ifPresent(o -> dto.setCurrentOwnerName(o.getOwnerName()));
            return dto;
        });
        return PagedResponse.from(dtoPage);
    }

    @Transactional(readOnly = true)
    public List<OwnershipRecordDto> getOwnershipHistory(UUID reRecordId) {
        if (!reRecordRepository.existsById(reRecordId)) {
            throw new ResourceNotFoundException("RE Record", "id", reRecordId);
        }
        return ownershipRecordRepository.findByReRecordIdOrderByCreatedAtDesc(reRecordId)
                .stream()
                .map(OwnershipRecordDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional
    public void refreshApprovalStatus(UUID reRecordId) {
        ReRecord record = reRecordRepository.findById(reRecordId)
                .orElseThrow(() -> new ResourceNotFoundException("RE Record", "id", reRecordId));

        WorkflowStatusResponse workflow = approvalWorkflowService.getWorkflow("RE_RECORD", reRecordId);
        String newStatus = mapWorkflowStatus(workflow.getOverallStatus());
        record.setApprovalStatus(newStatus);
        reRecordRepository.save(record);
    }

    private String mapWorkflowStatus(String overallStatus) {
        if ("APPROVED".equals(overallStatus)) return "APPROVED";
        if ("REJECTED".equals(overallStatus)) return "REJECTED";
        if ("IN_REVIEW".equals(overallStatus)) return "IN_REVIEW";
        return "DRAFT";
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new ForbiddenException("No authenticated user found");
        }
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
    }
}
