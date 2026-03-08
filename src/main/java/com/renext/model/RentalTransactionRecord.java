package com.renext.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "rental_transaction_records")
@EntityListeners(AuditingEntityListener.class)
public class RentalTransactionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "re_record_id", nullable = false)
    private UUID reRecordId;

    @Column(name = "leaser_name", length = 255)
    private String leaserName;

    @Column(name = "leaser_type", length = 20)
    private String leaserType = "OWNER";

    @Column(name = "leaser_user_id")
    private UUID leaserUserId;

    @Column(name = "tenant_name", length = 255)
    private String tenantName;

    @Column(name = "tenant_user_id")
    private UUID tenantUserId;

    @Column(name = "agent_name", length = 255)
    private String agentName;

    @Column(name = "agent_type", length = 20)
    private String agentType = "INDIVIDUAL";

    @Column(name = "agent_user_id")
    private UUID agentUserId;

    @Column(name = "rental_pricing_id")
    private UUID rentalPricingId;

    @Column(name = "brokerage_pricing_id")
    private UUID brokeragePricingId;

    @Column(name = "rental_timestamp")
    private ZonedDateTime rentalTimestamp;

    @Column(name = "rental_price_fixed_timestamp")
    private ZonedDateTime rentalPriceFixedTimestamp;

    @Column(name = "rental_price_reference", columnDefinition = "TEXT")
    private String rentalPriceReference;

    @Column(name = "brokerage_price_fixed_timestamp")
    private ZonedDateTime brokeragePriceFixedTimestamp;

    @Column(name = "brokerage_price_reference", columnDefinition = "TEXT")
    private String brokeragePriceReference;

    @Column(name = "contract_document_path", columnDefinition = "TEXT")
    private String contractDocumentPath;

    @Column(name = "agent_digital_signature", columnDefinition = "TEXT")
    private String agentDigitalSignature;

    @Column(name = "escrow_references", columnDefinition = "TEXT")
    private String escrowReferences;

    @Column(name = "money_flow_audit_trail", columnDefinition = "TEXT")
    private String moneyFlowAuditTrail;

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

    public RentalTransactionRecord() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getReRecordId() { return reRecordId; }
    public void setReRecordId(UUID reRecordId) { this.reRecordId = reRecordId; }

    public String getLeaserName() { return leaserName; }
    public void setLeaserName(String leaserName) { this.leaserName = leaserName; }

    public String getLeaserType() { return leaserType; }
    public void setLeaserType(String leaserType) { this.leaserType = leaserType; }

    public UUID getLeaserUserId() { return leaserUserId; }
    public void setLeaserUserId(UUID leaserUserId) { this.leaserUserId = leaserUserId; }

    public String getTenantName() { return tenantName; }
    public void setTenantName(String tenantName) { this.tenantName = tenantName; }

    public UUID getTenantUserId() { return tenantUserId; }
    public void setTenantUserId(UUID tenantUserId) { this.tenantUserId = tenantUserId; }

    public String getAgentName() { return agentName; }
    public void setAgentName(String agentName) { this.agentName = agentName; }

    public String getAgentType() { return agentType; }
    public void setAgentType(String agentType) { this.agentType = agentType; }

    public UUID getAgentUserId() { return agentUserId; }
    public void setAgentUserId(UUID agentUserId) { this.agentUserId = agentUserId; }

    public UUID getRentalPricingId() { return rentalPricingId; }
    public void setRentalPricingId(UUID rentalPricingId) { this.rentalPricingId = rentalPricingId; }

    public UUID getBrokeragePricingId() { return brokeragePricingId; }
    public void setBrokeragePricingId(UUID brokeragePricingId) { this.brokeragePricingId = brokeragePricingId; }

    public ZonedDateTime getRentalTimestamp() { return rentalTimestamp; }
    public void setRentalTimestamp(ZonedDateTime rentalTimestamp) { this.rentalTimestamp = rentalTimestamp; }

    public ZonedDateTime getRentalPriceFixedTimestamp() { return rentalPriceFixedTimestamp; }
    public void setRentalPriceFixedTimestamp(ZonedDateTime rentalPriceFixedTimestamp) { this.rentalPriceFixedTimestamp = rentalPriceFixedTimestamp; }

    public String getRentalPriceReference() { return rentalPriceReference; }
    public void setRentalPriceReference(String rentalPriceReference) { this.rentalPriceReference = rentalPriceReference; }

    public ZonedDateTime getBrokeragePriceFixedTimestamp() { return brokeragePriceFixedTimestamp; }
    public void setBrokeragePriceFixedTimestamp(ZonedDateTime brokeragePriceFixedTimestamp) { this.brokeragePriceFixedTimestamp = brokeragePriceFixedTimestamp; }

    public String getBrokeragePriceReference() { return brokeragePriceReference; }
    public void setBrokeragePriceReference(String brokeragePriceReference) { this.brokeragePriceReference = brokeragePriceReference; }

    public String getContractDocumentPath() { return contractDocumentPath; }
    public void setContractDocumentPath(String contractDocumentPath) { this.contractDocumentPath = contractDocumentPath; }

    public String getAgentDigitalSignature() { return agentDigitalSignature; }
    public void setAgentDigitalSignature(String agentDigitalSignature) { this.agentDigitalSignature = agentDigitalSignature; }

    public String getEscrowReferences() { return escrowReferences; }
    public void setEscrowReferences(String escrowReferences) { this.escrowReferences = escrowReferences; }

    public String getMoneyFlowAuditTrail() { return moneyFlowAuditTrail; }
    public void setMoneyFlowAuditTrail(String moneyFlowAuditTrail) { this.moneyFlowAuditTrail = moneyFlowAuditTrail; }

    public String getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; }

    public UUID getCreatedByUserId() { return createdByUserId; }
    public void setCreatedByUserId(UUID createdByUserId) { this.createdByUserId = createdByUserId; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }

    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; }
}
