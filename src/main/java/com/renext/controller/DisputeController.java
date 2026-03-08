package com.renext.controller;

import com.renext.dto.*;
import com.renext.model.ApprovalWorkflowStep;
import com.renext.model.User;
import com.renext.repository.UserRepository;
import com.renext.service.ApprovalWorkflowService;
import com.renext.service.DisputeService;
import com.renext.service.EntityAuditService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/disputes")
public class DisputeController {

    @Autowired private DisputeService disputeService;
    @Autowired private ApprovalWorkflowService approvalWorkflowService;
    @Autowired private EntityAuditService entityAuditService;
    @Autowired private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<ApiResponse<DisputeRecordDto>> create(@Valid @RequestBody CreateDisputeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(disputeService.createDispute(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<DisputeRecordDto>>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, Math.min(size, 100), sort);
        return ResponseEntity.ok(ApiResponse.success(disputeService.listDisputes(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DisputeRecordDto>> get(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(disputeService.getDispute(id)));
    }

    @GetMapping("/{id}/workflow")
    public ResponseEntity<ApiResponse<WorkflowStatusResponse>> getWorkflow(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(approvalWorkflowService.getWorkflow("DISPUTE_RECORD", id)));
    }

    @GetMapping("/{id}/audit")
    public ResponseEntity<ApiResponse<List<EntityAuditLogDto>>> getAuditTrail(@PathVariable UUID id) {
        List<EntityAuditLogDto> logs = entityAuditService.getAuditTrail("DISPUTE_RECORD", id)
                .stream().map(EntityAuditLogDto::fromEntity).collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(logs));
    }

    @PostMapping("/{id}/workflow/approve")
    public ResponseEntity<ApiResponse<WorkflowStatusResponse>> approveStep(
            @PathVariable UUID id, @Valid @RequestBody ApproveWorkflowStepRequest request) {
        User currentUser = getCurrentUser();
        ApprovalWorkflowStep step = approvalWorkflowService.approveCurrentStep(
                "DISPUTE_RECORD", id, currentUser.getId(), currentUser.getUsername(),
                currentUser.getUserType().name(), request.getRemarks());
        entityAuditService.logAction("DISPUTE_RECORD", id, currentUser.getId(),
                currentUser.getUsername(), "STEP_" + step.getStepNumber() + "_APPROVED", null, null);
        disputeService.refreshApprovalStatus(id);
        return ResponseEntity.ok(ApiResponse.success(approvalWorkflowService.getWorkflow("DISPUTE_RECORD", id)));
    }

    @PostMapping("/{id}/workflow/reject")
    public ResponseEntity<ApiResponse<WorkflowStatusResponse>> rejectStep(
            @PathVariable UUID id, @Valid @RequestBody ApproveWorkflowStepRequest request) {
        User currentUser = getCurrentUser();
        ApprovalWorkflowStep step = approvalWorkflowService.rejectCurrentStep(
                "DISPUTE_RECORD", id, currentUser.getId(), currentUser.getUsername(),
                currentUser.getUserType().name(), request.getRemarks());
        entityAuditService.logAction("DISPUTE_RECORD", id, currentUser.getId(),
                currentUser.getUsername(), "STEP_" + step.getStepNumber() + "_REJECTED", null, null);
        disputeService.refreshApprovalStatus(id);
        return ResponseEntity.ok(ApiResponse.success(approvalWorkflowService.getWorkflow("DISPUTE_RECORD", id)));
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new com.renext.exception.ResourceNotFoundException("User", "username", auth.getName()));
    }
}
