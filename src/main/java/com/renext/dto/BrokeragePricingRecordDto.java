package com.renext.dto;

import com.renext.model.BrokeragePricingRecord;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public class BrokeragePricingRecordDto {

    private UUID id;
    private UUID reRecordId;
    private BigDecimal amount;
    private ZonedDateTime recordedAt;
    private ZonedDateTime createdAt;

    public BrokeragePricingRecordDto() {}

    public static BrokeragePricingRecordDto fromEntity(BrokeragePricingRecord r) {
        BrokeragePricingRecordDto dto = new BrokeragePricingRecordDto();
        dto.setId(r.getId());
        dto.setReRecordId(r.getReRecordId());
        dto.setAmount(r.getAmount());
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
    public ZonedDateTime getRecordedAt() { return recordedAt; }
    public void setRecordedAt(ZonedDateTime recordedAt) { this.recordedAt = recordedAt; }
    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }
}
