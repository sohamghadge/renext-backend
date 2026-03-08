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

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class ProjectRecordService {

    private static final Logger log = LoggerFactory.getLogger(ProjectRecordService.class);

    @Autowired private ProjectRecordRepository projectRecordRepository;
    @Autowired private ReRecordRepository reRecordRepository;
    @Autowired private OwnershipRecordRepository ownershipRecordRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ApprovalWorkflowService approvalWorkflowService;
    @Autowired private EntityAuditService entityAuditService;

    @Transactional
    public ProjectRecordDto createProjectRecord(CreateProjectRecordRequest request) {
        User currentUser = getCurrentUser();

        if (currentUser.getUserType() != UserType.AGENT) {
            throw new ForbiddenException("Only AGENT can initiate development permits");
        }

        ProjectRecord record = new ProjectRecord();
        record.setProjectName(request.getProjectName());
        record.setDeveloperName(request.getDeveloperName());
        record.setDeveloperType(request.getDeveloperType());
        record.setDeveloperUserId(request.getDeveloperUserId());
        record.setSourceReRecordId(request.getSourceReRecordId());
        record.setOutcomeReRecordId(request.getOutcomeReRecordId());
        record.setAgentName(request.getAgentName());
        record.setAgentUserId(currentUser.getId());
        record.setApprovalStatus("DRAFT");
        record.setCreatedByUserId(currentUser.getId());

        ProjectRecord saved = projectRecordRepository.save(record);

        // Build specificUsers: find owner of source RE Record
        Map<String, UUID> specificUsers = new HashMap<>();
        if (request.getSourceReRecordId() != null) {
            ownershipRecordRepository.findFirstByReRecordIdAndIsCurrentTrue(request.getSourceReRecordId())
                    .ifPresent(o -> {
                        if (o.getOwnerUserId() != null) specificUsers.put("owner", o.getOwnerUserId());
                    });
        }
        if (request.getDeveloperUserId() != null) specificUsers.put("developer", request.getDeveloperUserId());
        specificUsers.put("agent", currentUser.getId());

        approvalWorkflowService.initializeWorkflow("PROJECT_RECORD", saved.getId(), "DEVELOPMENT_PERMIT", specificUsers);

        entityAuditService.logAction("PROJECT_RECORD", saved.getId(), currentUser.getId(),
                currentUser.getUsername(), "CREATED", saved.getProjectName(), null);

        log.info("Project record '{}' created by '{}'", saved.getId(), currentUser.getUsername());
        return ProjectRecordDto.fromEntity(saved);
    }

    @Transactional(readOnly = true)
    public ProjectRecordDto getProjectRecord(UUID id) {
        ProjectRecord record = projectRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Record", "id", id));
        return ProjectRecordDto.fromEntity(record);
    }

    @Transactional(readOnly = true)
    public PagedResponse<ProjectRecordDto> listProjectRecords(Pageable pageable) {
        Page<ProjectRecord> page = projectRecordRepository.findAll(pageable);
        return PagedResponse.from(page.map(ProjectRecordDto::fromEntity));
    }

    @Transactional
    public void refreshApprovalStatus(UUID id) {
        ProjectRecord record = projectRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project Record", "id", id));
        WorkflowStatusResponse workflow = approvalWorkflowService.getWorkflow("PROJECT_RECORD", id);
        String s = workflow.getOverallStatus();
        record.setApprovalStatus("APPROVED".equals(s) ? "APPROVED" : "REJECTED".equals(s) ? "REJECTED" : "IN_REVIEW".equals(s) ? "IN_REVIEW" : "DRAFT");
        projectRecordRepository.save(record);
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) throw new ForbiddenException("No authenticated user found");
        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", auth.getName()));
    }
}
