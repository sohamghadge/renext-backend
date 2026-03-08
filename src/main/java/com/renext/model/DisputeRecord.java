package com.renext.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "dispute_records")
@EntityListeners(AuditingEntityListener.class)
public class DisputeRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "re_record_id")
    private UUID reRecordId;

    @Column(name = "claimant_name", length = 255)
    private String claimantName;

    @Column(name = "claimant_type", length = 20)
    private String claimantType;

    @Column(name = "claimant_user_id")
    private UUID claimantUserId;

    @Column(name = "respondent_name", length = 255)
    private String respondentName;

    @Column(name = "respondent_type", length = 20)
    private String respondentType;

    @Column(name = "respondent_user_id")
    private UUID respondentUserId;

    @Column(name = "surveyor_user_id")
    private UUID surveyorUserId;

    @Column(name = "surveyor_remarks", columnDefinition = "TEXT")
    private String surveyorRemarks;

    @Column(name = "surveyor_document_path", columnDefinition = "TEXT")
    private String surveyorDocumentPath;

    @Column(name = "vro_digital_signature", columnDefinition = "TEXT")
    private String vroDigitalSignature;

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

    public DisputeRecord() {}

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
