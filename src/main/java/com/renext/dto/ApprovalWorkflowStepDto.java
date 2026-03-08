package com.renext.dto;

import com.renext.model.ApprovalWorkflowStep;

import java.time.ZonedDateTime;
import java.util.UUID;

public class ApprovalWorkflowStepDto {

    private UUID id;
    private String entityType;
    private UUID entityId;
    private String functionType;
    private Integer stepNumber;
    private String requiredRole;
    private UUID requiredUserId;
    private UUID approverUserId;
    private String approverName;
    private String status;
    private String digitalSignature;
    private String remarks;
    private ZonedDateTime signedAt;
    private ZonedDateTime createdAt;

    public ApprovalWorkflowStepDto() {}

    public static ApprovalWorkflowStepDto fromEntity(ApprovalWorkflowStep step) {
        ApprovalWorkflowStepDto dto = new ApprovalWorkflowStepDto();
        dto.setId(step.getId());
        dto.setEntityType(step.getEntityType());
        dto.setEntityId(step.getEntityId());
        dto.setFunctionType(step.getFunctionType());
        dto.setStepNumber(step.getStepNumber());
        dto.setRequiredRole(step.getRequiredRole());
        dto.setRequiredUserId(step.getRequiredUserId());
        dto.setApproverUserId(step.getApproverUserId());
        dto.setApproverName(step.getApproverName());
        dto.setStatus(step.getStatus());
        dto.setDigitalSignature(step.getDigitalSignature());
        dto.setRemarks(step.getRemarks());
        dto.setSignedAt(step.getSignedAt());
        dto.setCreatedAt(step.getCreatedAt());
        return dto;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }

    public UUID getEntityId() { return entityId; }
    public void setEntityId(UUID entityId) { this.entityId = entityId; }

    public String getFunctionType() { return functionType; }
    public void setFunctionType(String functionType) { this.functionType = functionType; }

    public Integer getStepNumber() { return stepNumber; }
    public void setStepNumber(Integer stepNumber) { this.stepNumber = stepNumber; }

    public String getRequiredRole() { return requiredRole; }
    public void setRequiredRole(String requiredRole) { this.requiredRole = requiredRole; }

    public UUID getRequiredUserId() { return requiredUserId; }
    public void setRequiredUserId(UUID requiredUserId) { this.requiredUserId = requiredUserId; }

    public UUID getApproverUserId() { return approverUserId; }
    public void setApproverUserId(UUID approverUserId) { this.approverUserId = approverUserId; }

    public String getApproverName() { return approverName; }
    public void setApproverName(String approverName) { this.approverName = approverName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDigitalSignature() { return digitalSignature; }
    public void setDigitalSignature(String digitalSignature) { this.digitalSignature = digitalSignature; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public ZonedDateTime getSignedAt() { return signedAt; }
    public void setSignedAt(ZonedDateTime signedAt) { this.signedAt = signedAt; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }
}
