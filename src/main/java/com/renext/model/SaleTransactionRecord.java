package com.renext.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "sale_transaction_records")
@EntityListeners(AuditingEntityListener.class)
public class SaleTransactionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "re_record_id", nullable = false)
    private UUID reRecordId;

    @Column(name = "seller_name", length = 255)
    private String sellerName;

    @Column(name = "seller_type", length = 20)
    private String sellerType = "OWNER";

    @Column(name = "seller_user_id")
    private UUID sellerUserId;

    @Column(name = "buyer_name", length = 255)
    private String buyerName;

    @Column(name = "buyer_user_id")
    private UUID buyerUserId;

    @Column(name = "agent_name", length = 255)
    private String agentName;

    @Column(name = "agent_type", length = 20)
    private String agentType = "INDIVIDUAL";

    @Column(name = "agent_user_id")
    private UUID agentUserId;

    @Column(name = "sale_pricing_id")
    private UUID salePricingId;

    @Column(name = "brokerage_pricing_id")
    private UUID brokeragePricingId;

    @Column(name = "sale_timestamp")
    private ZonedDateTime saleTimestamp;

    @Column(name = "sale_price_fixed_timestamp")
    private ZonedDateTime salePriceFixedTimestamp;

    @Column(name = "sale_price_reference", columnDefinition = "TEXT")
    private String salePriceReference;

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

    public SaleTransactionRecord() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getReRecordId() { return reRecordId; }
    public void setReRecordId(UUID reRecordId) { this.reRecordId = reRecordId; }

    public String getSellerName() { return sellerName; }
    public void setSellerName(String sellerName) { this.sellerName = sellerName; }

    public String getSellerType() { return sellerType; }
    public void setSellerType(String sellerType) { this.sellerType = sellerType; }

    public UUID getSellerUserId() { return sellerUserId; }
    public void setSellerUserId(UUID sellerUserId) { this.sellerUserId = sellerUserId; }

    public String getBuyerName() { return buyerName; }
    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }

    public UUID getBuyerUserId() { return buyerUserId; }
    public void setBuyerUserId(UUID buyerUserId) { this.buyerUserId = buyerUserId; }

    public String getAgentName() { return agentName; }
    public void setAgentName(String agentName) { this.agentName = agentName; }

    public String getAgentType() { return agentType; }
    public void setAgentType(String agentType) { this.agentType = agentType; }

    public UUID getAgentUserId() { return agentUserId; }
    public void setAgentUserId(UUID agentUserId) { this.agentUserId = agentUserId; }

    public UUID getSalePricingId() { return salePricingId; }
    public void setSalePricingId(UUID salePricingId) { this.salePricingId = salePricingId; }

    public UUID getBrokeragePricingId() { return brokeragePricingId; }
    public void setBrokeragePricingId(UUID brokeragePricingId) { this.brokeragePricingId = brokeragePricingId; }

    public ZonedDateTime getSaleTimestamp() { return saleTimestamp; }
    public void setSaleTimestamp(ZonedDateTime saleTimestamp) { this.saleTimestamp = saleTimestamp; }

    public ZonedDateTime getSalePriceFixedTimestamp() { return salePriceFixedTimestamp; }
    public void setSalePriceFixedTimestamp(ZonedDateTime salePriceFixedTimestamp) { this.salePriceFixedTimestamp = salePriceFixedTimestamp; }

    public String getSalePriceReference() { return salePriceReference; }
    public void setSalePriceReference(String salePriceReference) { this.salePriceReference = salePriceReference; }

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
