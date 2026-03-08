package com.renext.dto;

import com.renext.model.ProjectRecord;

import java.time.ZonedDateTime;
import java.util.UUID;

public class ProjectRecordDto {

    private UUID id;
    private String projectName;
    private String developerName;
    private String developerType;
    private UUID developerUserId;
    private UUID sourceReRecordId;
    private UUID outcomeReRecordId;
    private String agentName;
    private UUID agentUserId;
    private String agentDigitalSignature;
    private String approvalStatus;
    private UUID createdByUserId;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    public ProjectRecordDto() {}

    public static ProjectRecordDto fromEntity(ProjectRecord record) {
        ProjectRecordDto dto = new ProjectRecordDto();
        dto.setId(record.getId());
        dto.setProjectName(record.getProjectName());
        dto.setDeveloperName(record.getDeveloperName());
        dto.setDeveloperType(record.getDeveloperType());
        dto.setDeveloperUserId(record.getDeveloperUserId());
        dto.setSourceReRecordId(record.getSourceReRecordId());
        dto.setOutcomeReRecordId(record.getOutcomeReRecordId());
        dto.setAgentName(record.getAgentName());
        dto.setAgentUserId(record.getAgentUserId());
        dto.setAgentDigitalSignature(record.getAgentDigitalSignature());
        dto.setApprovalStatus(record.getApprovalStatus());
        dto.setCreatedByUserId(record.getCreatedByUserId());
        dto.setCreatedAt(record.getCreatedAt());
        dto.setUpdatedAt(record.getUpdatedAt());
        return dto;
    }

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
