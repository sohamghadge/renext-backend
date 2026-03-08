package com.renext.dto;

import com.renext.model.RentalPricingRecord;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public class RentalPricingRecordDto {

    private UUID id;
    private UUID reRecordId;
    private BigDecimal amount;
    private String periodUnit;
    private ZonedDateTime recordedAt;
    private ZonedDateTime createdAt;

    public RentalPricingRecordDto() {}

    public static RentalPricingRecordDto fromEntity(RentalPricingRecord r) {
        RentalPricingRecordDto dto = new RentalPricingRecordDto();
        dto.setId(r.getId());
        dto.setReRecordId(r.getReRecordId());
        dto.setAmount(r.getAmount());
        dto.setPeriodUnit(r.getPeriodUnit());
        dto.setRecordedAt(r.getRecordedAt());
        dto.setCreatedAt(r.getCreatedAt());
        return dto;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getReRecordId() { return reRecordId; }
    public void setReRecordId(UUID reRecordId) { this.reRecordId = reRecordId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getPeriodUnit() { return periodUnit; }
    public void setPeriodUnit(String periodUnit) { this.periodUnit = periodUnit; }
    public ZonedDateTime getRecordedAt() { return recordedAt; }
    public void setRecordedAt(ZonedDateTime recordedAt) { this.recordedAt = recordedAt; }
    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }
}
