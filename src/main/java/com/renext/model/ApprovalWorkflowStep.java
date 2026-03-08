package com.renext.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "approval_workflow_steps")
@EntityListeners(AuditingEntityListener.class)
public class ApprovalWorkflowStep {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "entity_type", nullable = false, length = 50)
    private String entityType;

    @Column(name = "entity_id", nullable = false)
    private UUID entityId;

    @Column(name = "function_type", nullable = false, length = 50)
    private String functionType;

    @Column(name = "step_number", nullable = false)
    private Integer stepNumber;

    @Column(name = "required_role", nullable = false, length = 50)
    private String requiredRole;

    @Column(name = "required_user_id")
    private UUID requiredUserId;

    @Column(name = "approver_user_id")
    private UUID approverUserId;

    @Column(name = "approver_name", length = 255)
    private String approverName;

    @Column(name = "status", nullable = false, length = 30)
    private String status = "PENDING";

    @Column(name = "digital_signature", length = 512)
    private String digitalSignature;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @Column(name = "signed_at")
    private ZonedDateTime signedAt;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    public ApprovalWorkflowStep() {}

    public ApprovalWorkflowStep(UUID id, String entityType, UUID entityId, String functionType,
                                 Integer stepNumber, String requiredRole, UUID requiredUserId,
                                 UUID approverUserId, String approverName, String status,
                                 String digitalSignature, String remarks, ZonedDateTime signedAt,
                                 ZonedDateTime createdAt) {
        this.id = id;
        this.entityType = entityType;
        this.entityId = entityId;
        this.functionType = functionType;
        this.stepNumber = stepNumber;
        this.requiredRole = requiredRole;
        this.requiredUserId = requiredUserId;
        this.approverUserId = approverUserId;
        this.approverName = approverName;
        this.status = status;
        this.digitalSignature = digitalSignature;
        this.remarks = remarks;
        this.signedAt = signedAt;
        this.createdAt = createdAt;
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

    public static ApprovalWorkflowStepBuilder builder() { return new ApprovalWorkflowStepBuilder(); }

    public static class ApprovalWorkflowStepBuilder {
        private UUID id;
        private String entityType;
        private UUID entityId;
        private String functionType;
        private Integer stepNumber;
        private String requiredRole;
        private UUID requiredUserId;
        private UUID approverUserId;
        private String approverName;
        private String status = "PENDING";
        private String digitalSignature;
        private String remarks;
        private ZonedDateTime signedAt;
        private ZonedDateTime createdAt;

        public ApprovalWorkflowStepBuilder id(UUID id) { this.id = id; return this; }
        public ApprovalWorkflowStepBuilder entityType(String entityType) { this.entityType = entityType; return this; }
        public ApprovalWorkflowStepBuilder entityId(UUID entityId) { this.entityId = entityId; return this; }
        public ApprovalWorkflowStepBuilder functionType(String functionType) { this.functionType = functionType; return this; }
        public ApprovalWorkflowStepBuilder stepNumber(Integer stepNumber) { this.stepNumber = stepNumber; return this; }
        public ApprovalWorkflowStepBuilder requiredRole(String requiredRole) { this.requiredRole = requiredRole; return this; }
        public ApprovalWorkflowStepBuilder requiredUserId(UUID requiredUserId) { this.requiredUserId = requiredUserId; return this; }
        public ApprovalWorkflowStepBuilder approverUserId(UUID approverUserId) { this.approverUserId = approverUserId; return this; }
        public ApprovalWorkflowStepBuilder approverName(String approverName) { this.approverName = approverName; return this; }
        public ApprovalWorkflowStepBuilder status(String status) { this.status = status; return this; }
        public ApprovalWorkflowStepBuilder digitalSignature(String digitalSignature) { this.digitalSignature = digitalSignature; return this; }
        public ApprovalWorkflowStepBuilder remarks(String remarks) { this.remarks = remarks; return this; }
        public ApprovalWorkflowStepBuilder signedAt(ZonedDateTime signedAt) { this.signedAt = signedAt; return this; }
        public ApprovalWorkflowStepBuilder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public ApprovalWorkflowStep build() {
            return new ApprovalWorkflowStep(id, entityType, entityId, functionType, stepNumber,
                    requiredRole, requiredUserId, approverUserId, approverName, status,
                    digitalSignature, remarks, signedAt, createdAt);
        }
    }
}
