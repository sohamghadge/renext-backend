package com.renext.dto;

import com.renext.model.DisputeRecord;

import java.time.ZonedDateTime;
import java.util.UUID;

public class DisputeRecordDto {

    private UUID id;
    private UUID reRecordId;
    private String claimantName;
    private String claimantType;
    private UUID claimantUserId;
    private String respondentName;
    private String respondentType;
    private UUID respondentUserId;
    private UUID surveyorUserId;
    private String surveyorRemarks;
    private String surveyorDocumentPath;
    private String vroDigitalSignature;
    private String approvalStatus;
    private UUID createdByUserId;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    public DisputeRecordDto() {}

    public static DisputeRecordDto fromEntity(DisputeRecord record) {
        DisputeRecordDto dto = new DisputeRecordDto();
        dto.setId(record.getId());
        dto.setReRecordId(record.getReRecordId());
        dto.setClaimantName(record.getClaimantName());
        dto.setClaimantType(record.getClaimantType());
        dto.setClaimantUserId(record.getClaimantUserId());
        dto.setRespondentName(record.getRespondentName());
        dto.setRespondentType(record.getRespondentType());
        dto.setRespondentUserId(record.getRespondentUserId());
        dto.setSurveyorUserId(record.getSurveyorUserId());
        dto.setSurveyorRemarks(record.getSurveyorRemarks());
        dto.setSurveyorDocumentPath(record.getSurveyorDocumentPath());
        dto.setVroDigitalSignature(record.getVroDigitalSignature());
        dto.setApprovalStatus(record.getApprovalStatus());
        dto.setCreatedByUserId(record.getCreatedByUserId());
        dto.setCreatedAt(record.getCreatedAt());
        dto.setUpdatedAt(record.getUpdatedAt());
        return dto;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getReRecordId() { return reRecordId; }
    public void setReRecordId(UUID reRecordId) { this.reRecordId = reRecordId; }

    public String getClaimantName() { return claimantName; }
    public void setClaimantName(String claimantName) { this.claimantName = claimantName; }

    public String getClaimantType() { return claimantType; }
    public void setClaimantType(String claimantType) { this.claimantType = claimantType; }

    public UUID getClaimantUserId() { return claimantUserId; }
    public void setClaimantUserId(UUID claimantUserId) { this.claimantUserId = claimantUserId; }

    public String getRespondentName() { return respondentName; }
    public void setRespondentName(String respondentName) { this.respondentName = respondentName; }

    public String getRespondentType() { return respondentType; }
    public void setRespondentType(String respondentType) { this.respondentType = respondentType; }

    public UUID getRespondentUserId() { return respondentUserId; }
    public void setRespondentUserId(UUID respondentUserId) { this.respondentUserId = respondentUserId; }

    public UUID getSurveyorUserId() { return surveyorUserId; }
    public void setSurveyorUserId(UUID surveyorUserId) { this.surveyorUserId = surveyorUserId; }

    public String getSurveyorRemarks() { return surveyorRemarks; }
    public void setSurveyorRemarks(String surveyorRemarks) { this.surveyorRemarks = surveyorRemarks; }

    public String getSurveyorDocumentPath() { return surveyorDocumentPath; }
    public void setSurveyorDocumentPath(String surveyorDocumentPath) { this.surveyorDocumentPath = surveyorDocumentPath; }

    public String getVroDigitalSignature() { return vroDigitalSignature; }
    public void setVroDigitalSignature(String vroDigitalSignature) { this.vroDigitalSignature = vroDigitalSignature; }

    public String getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; }

    public UUID getCreatedByUserId() { return createdByUserId; }
    public void setCreatedByUserId(UUID createdByUserId) { this.createdByUserId = createdByUserId; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }

    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; }
}
