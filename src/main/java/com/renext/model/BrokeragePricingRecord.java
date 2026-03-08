package com.renext.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "brokerage_pricing_records")
@EntityListeners(AuditingEntityListener.class)
public class BrokeragePricingRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "re_record_id")
    private UUID reRecordId;

    @Column(name = "amount", nullable = false, precision = 18, scale = 2)
    private BigDecimal amount;

    @Column(name = "recorded_at", nullable = false)
    private ZonedDateTime recordedAt;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    public BrokeragePricingRecord() {}

    public BrokeragePricingRecord(UUID id, UUID reRecordId, BigDecimal amount, ZonedDateTime recordedAt, ZonedDateTime createdAt) {
        this.id = id;
        this.reRecordId = reRecordId;
        this.amount = amount;
        this.recordedAt = recordedAt;
        this.createdAt = createdAt;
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

    public static BrokeragePricingRecordBuilder builder() { return new BrokeragePricingRecordBuilder(); }

    public static class BrokeragePricingRecordBuilder {
        private UUID id;
        private UUID reRecordId;
        private BigDecimal amount;
        private ZonedDateTime recordedAt;
        private ZonedDateTime createdAt;

        public BrokeragePricingRecordBuilder id(UUID id) { this.id = id; return this; }
        public BrokeragePricingRecordBuilder reRecordId(UUID reRecordId) { this.reRecordId = reRecordId; return this; }
        public BrokeragePricingRecordBuilder amount(BigDecimal amount) { this.amount = amount; return this; }
        public BrokeragePricingRecordBuilder recordedAt(ZonedDateTime recordedAt) { this.recordedAt = recordedAt; return this; }
        public BrokeragePricingRecordBuilder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public BrokeragePricingRecord build() {
            return new BrokeragePricingRecord(id, reRecordId, amount, recordedAt, createdAt);
        }
    }
}
