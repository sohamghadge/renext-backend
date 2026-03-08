package com.renext.service;

import com.renext.dto.*;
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

import java.util.UUID;

@Service
public class DisputeService {

    private static final Logger log = LoggerFactory.getLogger(DisputeService.class);

    @Autowired private DisputeRecordRepository disputeRecordRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ApprovalWorkflowService approvalWorkflowService;
    @Autowired private EntityAuditService entityAuditService;

    @Transactional
    public DisputeRecordDto createDispute(CreateDisputeRequest request) {
        User currentUser = getCurrentUser();

        if (currentUser.getUserType() != UserType.VRO) {
            throw new ForbiddenException("Only VRO can file dispute records");
        }

        DisputeRecord record = new DisputeRecord();
        record.setReRecordId(request.getReRecordId());
        record.setClaimantName(request.getClaimantName());
        record.setClaimantType(request.getClaimantType());
        record.setClaimantUserId(request.getClaimantUserId());
        record.setRespondentName(request.getRespondentName());
        record.setRespondentType(request.getRespondentType());
        record.setRespondentUserId(request.getRespondentUserId());
        record.setSurveyorUserId(request.getSurveyorUserId());
        record.setSurveyorRemarks(request.getSurveyorRemarks());
        record.setApprovalStatus("DRAFT");
        record.setCreatedByUserId(currentUser.getId());

        DisputeRecord saved = disputeRecordRepository.save(record);

        approvalWorkflowService.initializeWorkflow("DISPUTE_RECORD", saved.getId(), "DISPUTE_RESOLUTION", null);

        entityAuditService.logAction("DISPUTE_RECORD", saved.getId(), currentUser.getId(),
                currentUser.getUsername(), "CREATED", saved.getId().toString(), null);

        log.info("Dispute record '{}' created by '{}'", saved.getId(), currentUser.getUsername());
        return DisputeRecordDto.fromEntity(saved);
    }

    @Transactional(readOnly = true)
    public DisputeRecordDto getDispute(UUID id) {
        DisputeRecord record = disputeRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dispute", "id", id));
        return DisputeRecordDto.fromEntity(record);
    }

    @Transactional(readOnly = true)
    public PagedResponse<DisputeRecordDto> listDisputes(Pageable pageable) {
        Page<DisputeRecord> page = disputeRecordRepository.findAll(pageable);
        return PagedResponse.from(page.map(DisputeRecordDto::fromEntity));
    }

    @Transactional
    public void refreshApprovalStatus(UUID id) {
        DisputeRecord record = disputeRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dispute", "id", id));
        WorkflowStatusResponse workflow = approvalWorkflowService.getWorkflow("DISPUTE_RECORD", id);
        String s = workflow.getOverallStatus();
        record.setApprovalStatus("APPROVED".equals(s) ? "APPROVED" : "REJECTED".equals(s) ? "REJECTED" : "IN_REVIEW".equals(s) ? "IN_REVIEW" : "DRAFT");
        disputeRecordRepository.save(record);
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) throw new ForbiddenException("No authenticated user found");
        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", auth.getName()));
    }
}
