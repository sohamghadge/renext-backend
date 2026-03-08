package com.renext.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "re_records")
@EntityListeners(AuditingEntityListener.class)
public class ReRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "property_type", nullable = false, length = 100)
    private String propertyType;

    @Column(name = "unique_property_identifier", nullable = false, length = 100, unique = true)
    private String uniquePropertyIdentifier;

    @Column(name = "address", nullable = false, columnDefinition = "TEXT")
    private String address;

    @Column(name = "latitude", precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(name = "area_size", precision = 12, scale = 2)
    private BigDecimal areaSize;

    @Column(name = "area_unit", length = 20)
    private String areaUnit;

    @Column(name = "village", length = 100)
    private String village;

    @Column(name = "mandal", length = 100)
    private String mandal;

    @Column(name = "district", length = 100)
    private String district;

    @Column(name = "state", length = 100)
    private String state;

    @Column(name = "surveyor_user_id")
    private UUID surveyorUserId;

    @Column(name = "surveyor_remarks", columnDefinition = "TEXT")
    private String surveyorRemarks;

    @Column(name = "surveyor_document_path", columnDefinition = "TEXT")
    private String surveyorDocumentPath;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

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

    public ReRecord() {}

    public ReRecord(UUID id, String propertyType, String uniquePropertyIdentifier, String address,
                    BigDecimal latitude, BigDecimal longitude, BigDecimal areaSize, String areaUnit,
                    String village, String mandal, String district, String state,
                    UUID surveyorUserId, String surveyorRemarks, String surveyorDocumentPath,
                    Boolean isActive, String approvalStatus, UUID createdByUserId,
                    ZonedDateTime createdAt, ZonedDateTime updatedAt) {
        this.id = id;
        this.propertyType = propertyType;
        this.uniquePropertyIdentifier = uniquePropertyIdentifier;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.areaSize = areaSize;
        this.areaUnit = areaUnit;
        this.village = village;
        this.mandal = mandal;
        this.district = district;
        this.state = state;
        this.surveyorUserId = surveyorUserId;
        this.surveyorRemarks = surveyorRemarks;
        this.surveyorDocumentPath = surveyorDocumentPath;
        this.isActive = isActive;
        this.approvalStatus = approvalStatus;
        this.createdByUserId = createdByUserId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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

    public static ReRecordBuilder builder() { return new ReRecordBuilder(); }

    public static class ReRecordBuilder {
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
        private Boolean isActive = true;
        private String approvalStatus = "DRAFT";
        private UUID createdByUserId;
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;

        public ReRecordBuilder id(UUID id) { this.id = id; return this; }
        public ReRecordBuilder propertyType(String propertyType) { this.propertyType = propertyType; return this; }
        public ReRecordBuilder uniquePropertyIdentifier(String upi) { this.uniquePropertyIdentifier = upi; return this; }
        public ReRecordBuilder address(String address) { this.address = address; return this; }
        public ReRecordBuilder latitude(BigDecimal latitude) { this.latitude = latitude; return this; }
        public ReRecordBuilder longitude(BigDecimal longitude) { this.longitude = longitude; return this; }
        public ReRecordBuilder areaSize(BigDecimal areaSize) { this.areaSize = areaSize; return this; }
        public ReRecordBuilder areaUnit(String areaUnit) { this.areaUnit = areaUnit; return this; }
        public ReRecordBuilder village(String village) { this.village = village; return this; }
        public ReRecordBuilder mandal(String mandal) { this.mandal = mandal; return this; }
        public ReRecordBuilder district(String district) { this.district = district; return this; }
        public ReRecordBuilder state(String state) { this.state = state; return this; }
        public ReRecordBuilder surveyorUserId(UUID surveyorUserId) { this.surveyorUserId = surveyorUserId; return this; }
        public ReRecordBuilder surveyorRemarks(String surveyorRemarks) { this.surveyorRemarks = surveyorRemarks; return this; }
        public ReRecordBuilder surveyorDocumentPath(String surveyorDocumentPath) { this.surveyorDocumentPath = surveyorDocumentPath; return this; }
        public ReRecordBuilder isActive(Boolean isActive) { this.isActive = isActive; return this; }
        public ReRecordBuilder approvalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; return this; }
        public ReRecordBuilder createdByUserId(UUID createdByUserId) { this.createdByUserId = createdByUserId; return this; }
        public ReRecordBuilder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ReRecordBuilder updatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public ReRecord build() {
            return new ReRecord(id, propertyType, uniquePropertyIdentifier, address, latitude, longitude,
                    areaSize, areaUnit, village, mandal, district, state, surveyorUserId,
                    surveyorRemarks, surveyorDocumentPath, isActive, approvalStatus, createdByUserId,
                    createdAt, updatedAt);
        }
    }
}
