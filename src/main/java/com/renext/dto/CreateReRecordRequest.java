package com.renext.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class CreateReRecordRequest {

    @NotBlank(message = "Property type is required")
    private String propertyType;

    @NotBlank(message = "Unique property identifier is required")
    private String uniquePropertyIdentifier;

    @NotBlank(message = "Address is required")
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

    @NotBlank(message = "Owner name is required")
    private String ownerName;

    @NotBlank(message = "Owner type is required")
    private String ownerType;

    private UUID ownerUserId;
    private LocalDate ownershipIssuanceDate;
    private String ownerStatus;

    public CreateReRecordRequest() {}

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

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getOwnerType() { return ownerType; }
    public void setOwnerType(String ownerType) { this.ownerType = ownerType; }

    public UUID getOwnerUserId() { return ownerUserId; }
    public void setOwnerUserId(UUID ownerUserId) { this.ownerUserId = ownerUserId; }

    public LocalDate getOwnershipIssuanceDate() { return ownershipIssuanceDate; }
    public void setOwnershipIssuanceDate(LocalDate ownershipIssuanceDate) { this.ownershipIssuanceDate = ownershipIssuanceDate; }

    public String getOwnerStatus() { return ownerStatus; }
    public void setOwnerStatus(String ownerStatus) { this.ownerStatus = ownerStatus; }
}
