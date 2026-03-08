package com.renext.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "rental_pricing_records")
@EntityListeners(AuditingEntityListener.class)
public class RentalPricingRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "re_record_id")
    private UUID reRecordId;

    @Column(name = "amount", nullable = false, precision = 18, scale = 2)
    private BigDecimal amount;

    @Column(name = "period_unit", length = 20)
    private String periodUnit = "MONTH";

    @Column(name = "recorded_at", nullable = false)
    private ZonedDateTime recordedAt;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    public RentalPricingRecord() {}

    public RentalPricingRecord(UUID id, UUID reRecordId, BigDecimal amount, String periodUnit,
                                ZonedDateTime recordedAt, ZonedDateTime createdAt) {
        this.id = id;
        this.reRecordId = reRecordId;
        this.amount = amount;
        this.periodUnit = periodUnit;
        this.recordedAt = recordedAt;
        this.createdAt = createdAt;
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

    public static RentalPricingRecordBuilder builder() { return new RentalPricingRecordBuilder(); }

    public static class RentalPricingRecordBuilder {
        private UUID id;
        private UUID reRecordId;
        private BigDecimal amount;
        private String periodUnit = "MONTH";
        private ZonedDateTime recordedAt;
        private ZonedDateTime createdAt;

        public RentalPricingRecordBuilder id(UUID id) { this.id = id; return this; }
        public RentalPricingRecordBuilder reRecordId(UUID reRecordId) { this.reRecordId = reRecordId; return this; }
        public RentalPricingRecordBuilder amount(BigDecimal amount) { this.amount = amount; return this; }
        public RentalPricingRecordBuilder periodUnit(String periodUnit) { this.periodUnit = periodUnit; return this; }
        public RentalPricingRecordBuilder recordedAt(ZonedDateTime recordedAt) { this.recordedAt = recordedAt; return this; }
        public RentalPricingRecordBuilder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public RentalPricingRecord build() {
            return new RentalPricingRecord(id, reRecordId, amount, periodUnit, recordedAt, createdAt);
        }
    }
}
