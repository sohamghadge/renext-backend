package com.renext.dto;

import com.renext.model.SaleTransactionRecord;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public class SaleTransactionDto {

    private UUID id;
    private UUID reRecordId;
    private String sellerName;
    private String sellerType;
    private UUID sellerUserId;
    private String buyerName;
    private UUID buyerUserId;
    private String agentName;
    private String agentType;
    private UUID agentUserId;
    private UUID salePricingId;
    private UUID brokeragePricingId;
    private ZonedDateTime saleTimestamp;
    private ZonedDateTime salePriceFixedTimestamp;
    private String salePriceReference;
    private ZonedDateTime brokeragePriceFixedTimestamp;
    private String brokeragePriceReference;
    private String contractDocumentPath;
    private String agentDigitalSignature;
    private String escrowReferences;
    private String moneyFlowAuditTrail;
    private String approvalStatus;
    private UUID createdByUserId;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
    // Computed from pricing records
    private BigDecimal saleAmount;
    private BigDecimal brokerageAmount;

    public SaleTransactionDto() {}

    public static SaleTransactionDto fromEntity(SaleTransactionRecord record) {
        SaleTransactionDto dto = new SaleTransactionDto();
        dto.setId(record.getId());
        dto.setReRecordId(record.getReRecordId());
        dto.setSellerName(record.getSellerName());
        dto.setSellerType(record.getSellerType());
        dto.setSellerUserId(record.getSellerUserId());
        dto.setBuyerName(record.getBuyerName());
        dto.setBuyerUserId(record.getBuyerUserId());
        dto.setAgentName(record.getAgentName());
        dto.setAgentType(record.getAgentType());
        dto.setAgentUserId(record.getAgentUserId());
        dto.setSalePricingId(record.getSalePricingId());
        dto.setBrokeragePricingId(record.getBrokeragePricingId());
        dto.setSaleTimestamp(record.getSaleTimestamp());
        dto.setSalePriceFixedTimestamp(record.getSalePriceFixedTimestamp());
        dto.setSalePriceReference(record.getSalePriceReference());
        dto.setBrokeragePriceFixedTimestamp(record.getBrokeragePriceFixedTimestamp());
        dto.setBrokeragePriceReference(record.getBrokeragePriceReference());
        dto.setContractDocumentPath(record.getContractDocumentPath());
        dto.setAgentDigitalSignature(record.getAgentDigitalSignature());
        dto.setEscrowReferences(record.getEscrowReferences());
        dto.setMoneyFlowAuditTrail(record.getMoneyFlowAuditTrail());
        dto.setApprovalStatus(record.getApprovalStatus());
        dto.setCreatedByUserId(record.getCreatedByUserId());
        dto.setCreatedAt(record.getCreatedAt());
        dto.setUpdatedAt(record.getUpdatedAt());
        return dto;
    }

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

    public BigDecimal getSaleAmount() { return saleAmount; }
    public void setSaleAmount(BigDecimal saleAmount) { this.saleAmount = saleAmount; }

    public BigDecimal getBrokerageAmount() { return brokerageAmount; }
    public void setBrokerageAmount(BigDecimal brokerageAmount) { this.brokerageAmount = brokerageAmount; }
}
