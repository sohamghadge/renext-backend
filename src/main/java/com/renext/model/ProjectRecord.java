package com.renext.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "project_records")
@EntityListeners(AuditingEntityListener.class)
public class ProjectRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "project_name", nullable = false, length = 255)
    private String projectName;

    @Column(name = "developer_name", nullable = false, length = 255)
    private String developerName;

    @Column(name = "developer_type", nullable = false, length = 20)
    private String developerType;

    @Column(name = "developer_user_id")
    private UUID developerUserId;

    @Column(name = "source_re_record_id")
    private UUID sourceReRecordId;

    @Column(name = "outcome_re_record_id")
    private UUID outcomeReRecordId;

    @Column(name = "agent_name", length = 255)
    private String agentName;

    @Column(name = "agent_user_id")
    private UUID agentUserId;

    @Column(name = "agent_digital_signature", columnDefinition = "TEXT")
    private String agentDigitalSignature;

    @Column(name = "approval_status", nullable = false, length = 30)
    private String approvalStatus = "DRAFT";

    @Column(name = "created_by_user_id")
    private UUID createdByUserId;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    public ProjectRecord() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public String getDeveloperName() { return developerName; }
    public void setDeveloperName(String developerName) { this.developerName = developerName; }

    public String getDeveloperType() { return developerType; }
    public void setDeveloperType(String developerType) { this.developerType = developerType; }

    public UUID getDeveloperUserId() { return developerUserId; }
    public void setDeveloperUserId(UUID developerUserId) { this.developerUserId = developerUserId; }

    public UUID getSourceReRecordId() { return sourceReRecordId; }
    public void setSourceReRecordId(UUID sourceReRecordId) { this.sourceReRecordId = sourceReRecordId; }

    public UUID getOutcomeReRecordId() { return outcomeReRecordId; }
    public void setOutcomeReRecordId(UUID outcomeReRecordId) { this.outcomeReRecordId = outcomeReRecordId; }

    public String getAgentName() { return agentName; }
    public void setAgentName(String agentName) { this.agentName = agentName; }

    public UUID getAgentUserId() { return agentUserId; }
    public void setAgentUserId(UUID agentUserId) { this.agentUserId = agentUserId; }

    public String getAgentDigitalSignature() { return agentDigitalSignature; }
    public void setAgentDigitalSignature(String agentDigitalSignature) { this.agentDigitalSignature = agentDigitalSignature; }

    public String getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; }

    public UUID getCreatedByUserId() { return createdByUserId; }
    public void setCreatedByUserId(UUID createdByUserId) { this.createdByUserId = createdByUserId; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }

    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; }
}
