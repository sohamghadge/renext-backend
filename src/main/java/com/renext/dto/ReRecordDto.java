package com.renext.dto;

import com.renext.model.ReRecord;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public class ReRecordDto {

    private UUID id;
    private String propertyType;
    private String uniquePropertyIdentifier;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private BigDecimal areaSize;
    private String areaUnit;
    private String village;
    private String mandal;
    private String district;
    private String state;
    private UUID surveyorUserId;
    private String surveyorRemarks;
    private String surveyorDocumentPath;
    private Boolean isActive;
    private String approvalStatus;
    private UUID createdByUserId;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
    // Computed fields
    private String currentOwnerName;
    private Integer currentStep;
    private Integer totalSteps;

    public ReRecordDto() {}

    public static ReRecordDto fromEntity(ReRecord record) {
        ReRecordDto dto = new ReRecordDto();
        dto.setId(record.getId());
        dto.setPropertyType(record.getPropertyType());
        dto.setUniquePropertyIdentifier(record.getUniquePropertyIdentifier());
        dto.setAddress(record.getAddress());
        dto.setLatitude(record.getLatitude());
        dto.setLongitude(record.getLongitude());
        dto.setAreaSize(record.getAreaSize());
        dto.setAreaUnit(record.getAreaUnit());
        dto.setVillage(record.getVillage());
        dto.setMandal(record.getMandal());
        dto.setDistrict(record.getDistrict());
        dto.setState(record.getState());
        dto.setSurveyorUserId(record.getSurveyorUserId());
        dto.setSurveyorRemarks(record.getSurveyorRemarks());
        dto.setSurveyorDocumentPath(record.getSurveyorDocumentPath());
        dto.setIsActive(record.getIsActive());
        dto.setApprovalStatus(record.getApprovalStatus());
        dto.setCreatedByUserId(record.getCreatedByUserId());
        dto.setCreatedAt(record.getCreatedAt());
        dto.setUpdatedAt(record.getUpdatedAt());
        return dto;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getPropertyType() { return propertyType; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }

    public String getUniquePropertyIdentifier() { return uniquePropertyIdentifier; }
    public void setUniquePropertyIdentifier(String uniquePropertyIdentifier) { this.uniquePropertyIdentifier = uniquePropertyIdentifier; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public BigDecimal getLatitude() { return latitude; }
    public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }

    public BigDecimal getLongitude() { return longitude; }
    public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }

    public BigDecimal getAreaSize() { return areaSize; }
    public void setAreaSize(BigDecimal areaSize) { this.areaSize = areaSize; }

    public String getAreaUnit() { return areaUnit; }
    public void setAreaUnit(String areaUnit) { this.areaUnit = areaUnit; }

    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }

    public String getMandal() { return mandal; }
    public void setMandal(String mandal) { this.mandal = mandal; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public UUID getSurveyorUserId() { return surveyorUserId; }
    public void setSurveyorUserId(UUID surveyorUserId) { this.surveyorUserId = surveyorUserId; }

    public String getSurveyorRemarks() { return surveyorRemarks; }
    public void setSurveyorRemarks(String surveyorRemarks) { this.surveyorRemarks = surveyorRemarks; }

    public String getSurveyorDocumentPath() { return surveyorDocumentPath; }
    public void setSurveyorDocumentPath(String surveyorDocumentPath) { this.surveyorDocumentPath = surveyorDocumentPath; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public String getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; }

    public UUID getCreatedByUserId() { return createdByUserId; }
    public void setCreatedByUserId(UUID createdByUserId) { this.createdByUserId = createdByUserId; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }

    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; }

    public String getCurrentOwnerName() { return currentOwnerName; }
    public void setCurrentOwnerName(String currentOwnerName) { this.currentOwnerName = currentOwnerName; }

    public Integer getCurrentStep() { return currentStep; }
    public void setCurrentStep(Integer currentStep) { this.currentStep = currentStep; }

    public Integer getTotalSteps() { return totalSteps; }
    public void setTotalSteps(Integer totalSteps) { this.totalSteps = totalSteps; }
}
