package com.renext.dto;

import java.util.List;
import java.util.UUID;

public class WorkflowStatusResponse {

    private String entityType;
    private UUID entityId;
    private String functionType;
    private int currentStep;
    private int totalSteps;
    private String overallStatus;
    private List<ApprovalWorkflowStepDto> steps;

    public WorkflowStatusResponse() {}

    public WorkflowStatusResponse(String entityType, UUID entityId, String functionType,
                                   int currentStep, int totalSteps, String overallStatus,
                                   List<ApprovalWorkflowStepDto> steps) {
        this.entityType = entityType;
        this.entityId = entityId;
        this.functionType = functionType;
        this.currentStep = currentStep;
        this.totalSteps = totalSteps;
        this.overallStatus = overallStatus;
        this.steps = steps;
    }

    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }

    public UUID getEntityId() { return entityId; }
    public void setEntityId(UUID entityId) { this.entityId = entityId; }

    public String getFunctionType() { return functionType; }
    public void setFunctionType(String functionType) { this.functionType = functionType; }

    public int getCurrentStep() { return currentStep; }
    public void setCurrentStep(int currentStep) { this.currentStep = currentStep; }

    public int getTotalSteps() { return totalSteps; }
    public void setTotalSteps(int totalSteps) { this.totalSteps = totalSteps; }

    public String getOverallStatus() { return overallStatus; }
    public void setOverallStatus(String overallStatus) { this.overallStatus = overallStatus; }

    public List<ApprovalWorkflowStepDto> getSteps() { return steps; }
    public void setSteps(List<ApprovalWorkflowStepDto> steps) { this.steps = steps; }

    public static WorkflowStatusResponseBuilder builder() { return new WorkflowStatusResponseBuilder(); }

    public static class WorkflowStatusResponseBuilder {
        private String entityType;
        private UUID entityId;
        private String functionType;
        private int currentStep;
        private int totalSteps;
        private String overallStatus;
        private List<ApprovalWorkflowStepDto> steps;

        public WorkflowStatusResponseBuilder entityType(String entityType) { this.entityType = entityType; return this; }
        public WorkflowStatusResponseBuilder entityId(UUID entityId) { this.entityId = entityId; return this; }
        public WorkflowStatusResponseBuilder functionType(String functionType) { this.functionType = functionType; return this; }
        public WorkflowStatusResponseBuilder currentStep(int currentStep) { this.currentStep = currentStep; return this; }
        public WorkflowStatusResponseBuilder totalSteps(int totalSteps) { this.totalSteps = totalSteps; return this; }
        public WorkflowStatusResponseBuilder overallStatus(String overallStatus) { this.overallStatus = overallStatus; return this; }
        public WorkflowStatusResponseBuilder steps(List<ApprovalWorkflowStepDto> steps) { this.steps = steps; return this; }

        public WorkflowStatusResponse build() {
            return new WorkflowStatusResponse(entityType, entityId, functionType, currentStep, totalSteps, overallStatus, steps);
        }
    }
}
