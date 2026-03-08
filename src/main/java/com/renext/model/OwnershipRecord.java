package com.renext.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "ownership_records")
@EntityListeners(AuditingEntityListener.class)
public class OwnershipRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "re_record_id", nullable = false)
    private UUID reRecordId;

    @Column(name = "owner_user_id")
    private UUID ownerUserId;

    @Column(name = "owner_name", nullable = false, length = 255)
    private String ownerName;

    @Column(name = "owner_type", nullable = false, length = 20)
    private String ownerType;

    @Column(name = "ownership_issuance_date")
    private LocalDate ownershipIssuanceDate;

    @Column(name = "owner_status", nullable = false, length = 30)
    private String ownerStatus = "ACTIVE";

    @Column(name = "is_current", nullable = false)
    private Boolean isCurrent = true;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    public OwnershipRecord() {}

    public OwnershipRecord(UUID id, UUID reRecordId, UUID ownerUserId, String ownerName, String ownerType,
                            LocalDate ownershipIssuanceDate, String ownerStatus, Boolean isCurrent,
                            ZonedDateTime createdAt, ZonedDateTime updatedAt) {
        this.id = id;
        this.reRecordId = reRecordId;
        this.ownerUserId = ownerUserId;
        this.ownerName = ownerName;
        this.ownerType = ownerType;
        this.ownershipIssuanceDate = ownershipIssuanceDate;
        this.ownerStatus = ownerStatus;
        this.isCurrent = isCurrent;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getReRecordId() { return reRecordId; }
    public void setReRecordId(UUID reRecordId) { this.reRecordId = reRecordId; }

    public UUID getOwnerUserId() { return ownerUserId; }
    public void setOwnerUserId(UUID ownerUserId) { this.ownerUserId = ownerUserId; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getOwnerType() { return ownerType; }
    public void setOwnerType(String ownerType) { this.ownerType = ownerType; }

    public LocalDate getOwnershipIssuanceDate() { return ownershipIssuanceDate; }
    public void setOwnershipIssuanceDate(LocalDate ownershipIssuanceDate) { this.ownershipIssuanceDate = ownershipIssuanceDate; }

    public String getOwnerStatus() { return ownerStatus; }
    public void setOwnerStatus(String ownerStatus) { this.ownerStatus = ownerStatus; }

    public Boolean getIsCurrent() { return isCurrent; }
    public void setIsCurrent(Boolean isCurrent) { this.isCurrent = isCurrent; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }

    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static OwnershipRecordBuilder builder() { return new OwnershipRecordBuilder(); }

    public static class OwnershipRecordBuilder {
        private UUID id;
        private UUID reRecordId;
        private UUID ownerUserId;
        private String ownerName;
        private String ownerType;
        private LocalDate ownershipIssuanceDate;
        private String ownerStatus = "ACTIVE";
        private Boolean isCurrent = true;
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;

        public OwnershipRecordBuilder id(UUID id) { this.id = id; return this; }
        public OwnershipRecordBuilder reRecordId(UUID reRecordId) { this.reRecordId = reRecordId; return this; }
        public OwnershipRecordBuilder ownerUserId(UUID ownerUserId) { this.ownerUserId = ownerUserId; return this; }
        public OwnershipRecordBuilder ownerName(String ownerName) { this.ownerName = ownerName; return this; }
        public OwnershipRecordBuilder ownerType(String ownerType) { this.ownerType = ownerType; return this; }
        public OwnershipRecordBuilder ownershipIssuanceDate(LocalDate d) { this.ownershipIssuanceDate = d; return this; }
        public OwnershipRecordBuilder ownerStatus(String ownerStatus) { this.ownerStatus = ownerStatus; return this; }
        public OwnershipRecordBuilder isCurrent(Boolean isCurrent) { this.isCurrent = isCurrent; return this; }
        public OwnershipRecordBuilder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }
        public OwnershipRecordBuilder updatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public OwnershipRecord build() {
            return new OwnershipRecord(id, reRecordId, ownerUserId, ownerName, ownerType,
                    ownershipIssuanceDate, ownerStatus, isCurrent, createdAt, updatedAt);
        }
    }
}
