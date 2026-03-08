package com.renext.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public class CreateProjectRecordRequest {

    @NotBlank(message = "Project name is required")
    private String projectName;

    @NotBlank(message = "Developer name is required")
    private String developerName;

    @NotBlank(message = "Developer type is required")
    private String developerType;

    private UUID developerUserId;
    private UUID sourceReRecordId;
    private UUID outcomeReRecordId;
    private String agentName;
    private UUID agentUserId;

    public CreateProjectRecordRequest() {}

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
}
