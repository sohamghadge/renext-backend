package com.renext.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public class CreateRentalTransactionRequest {

    @NotNull(message = "RE Record ID is required")
    private UUID reRecordId;

    @NotBlank(message = "Leaser name is required")
    private String leaserName;

    private String leaserType;
    private UUID leaserUserId;

    @NotBlank(message = "Tenant name is required")
    private String tenantName;

    private UUID tenantUserId;

    @NotBlank(message = "Agent name is required")
    private String agentName;

    private String agentType;

    @NotNull(message = "Agent user ID is required")
    private UUID agentUserId;

    @NotNull(message = "Rental amount is required")
    private BigDecimal rentalAmount;

    private String periodUnit;
    private String rentalPriceReference;

    @NotNull(message = "Brokerage amount is required")
    private BigDecimal brokerageAmount;

    private String brokeragePriceReference;
    private String escrowReferences;
    private String moneyFlowAuditTrail;

    public CreateRentalTransactionRequest() {}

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

    public BigDecimal getRentalAmount() { return rentalAmount; }
    public void setRentalAmount(BigDecimal rentalAmount) { this.rentalAmount = rentalAmount; }

    public String getPeriodUnit() { return periodUnit; }
    public void setPeriodUnit(String periodUnit) { this.periodUnit = periodUnit; }

    public String getRentalPriceReference() { return rentalPriceReference; }
    public void setRentalPriceReference(String rentalPriceReference) { this.rentalPriceReference = rentalPriceReference; }

    public BigDecimal getBrokerageAmount() { return brokerageAmount; }
    public void setBrokerageAmount(BigDecimal brokerageAmount) { this.brokerageAmount = brokerageAmount; }

    public String getBrokeragePriceReference() { return brokeragePriceReference; }
    public void setBrokeragePriceReference(String brokeragePriceReference) { this.brokeragePriceReference = brokeragePriceReference; }

    public String getEscrowReferences() { return escrowReferences; }
    public void setEscrowReferences(String escrowReferences) { this.escrowReferences = escrowReferences; }

    public String getMoneyFlowAuditTrail() { return moneyFlowAuditTrail; }
    public void setMoneyFlowAuditTrail(String moneyFlowAuditTrail) { this.moneyFlowAuditTrail = moneyFlowAuditTrail; }
}
