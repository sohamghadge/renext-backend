package com.renext.dto;

import com.renext.model.RentalTransactionRecord;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public class RentalTransactionDto {

    private UUID id;
    private UUID reRecordId;
    private String leaserName;
    private String leaserType;
    private UUID leaserUserId;
    private String tenantName;
    private UUID tenantUserId;
    private String agentName;
    private String agentType;
    private UUID agentUserId;
    private UUID rentalPricingId;
    private UUID brokeragePricingId;
    private ZonedDateTime rentalTimestamp;
    private ZonedDateTime rentalPriceFixedTimestamp;
    private String rentalPriceReference;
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
    // Computed
    private BigDecimal rentalAmount;
    private BigDecimal brokerageAmount;

    public RentalTransactionDto() {}

    public static RentalTransactionDto fromEntity(RentalTransactionRecord record) {
        RentalTransactionDto dto = new RentalTransactionDto();
        dto.setId(record.getId());
        dto.setReRecordId(record.getReRecordId());
        dto.setLeaserName(record.getLeaserName());
        dto.setLeaserType(record.getLeaserType());
        dto.setLeaserUserId(record.getLeaserUserId());
        dto.setTenantName(record.getTenantName());
        dto.setTenantUserId(record.getTenantUserId());
        dto.setAgentName(record.getAgentName());
        dto.setAgentType(record.getAgentType());
        dto.setAgentUserId(record.getAgentUserId());
        dto.setRentalPricingId(record.getRentalPricingId());
        dto.setBrokeragePricingId(record.getBrokeragePricingId());
        dto.setRentalTimestamp(record.getRentalTimestamp());
        dto.setRentalPriceFixedTimestamp(record.getRentalPriceFixedTimestamp());
        dto.setRentalPriceReference(record.getRentalPriceReference());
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

    public BigDecimal getRentalAmount() { return rentalAmount; }
    public void setRentalAmount(BigDecimal rentalAmount) { this.rentalAmount = rentalAmount; }

    public BigDecimal getBrokerageAmount() { return brokerageAmount; }
    public void setBrokerageAmount(BigDecimal brokerageAmount) { this.brokerageAmount = brokerageAmount; }
}
