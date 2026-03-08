package com.renext.dto;

import com.renext.model.OwnershipRecord;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.UUID;

public class OwnershipRecordDto {

    private UUID id;
    private UUID reRecordId;
    private UUID ownerUserId;
    private String ownerName;
    private String ownerType;
    private LocalDate ownershipIssuanceDate;
    private String ownerStatus;
    private Boolean isCurrent;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    public OwnershipRecordDto() {}

    public static OwnershipRecordDto fromEntity(OwnershipRecord record) {
        OwnershipRecordDto dto = new OwnershipRecordDto();
        dto.setId(record.getId());
        dto.setReRecordId(record.getReRecordId());
        dto.setOwnerUserId(record.getOwnerUserId());
        dto.setOwnerName(record.getOwnerName());
        dto.setOwnerType(record.getOwnerType());
        dto.setOwnershipIssuanceDate(record.getOwnershipIssuanceDate());
        dto.setOwnerStatus(record.getOwnerStatus());
        dto.setIsCurrent(record.getIsCurrent());
        dto.setCreatedAt(record.getCreatedAt());
        dto.setUpdatedAt(record.getUpdatedAt());
        return dto;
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
}
