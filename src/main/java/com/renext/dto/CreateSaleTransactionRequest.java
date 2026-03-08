package com.renext.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public class CreateSaleTransactionRequest {

    @NotNull(message = "RE Record ID is required")
    private UUID reRecordId;

    @NotBlank(message = "Seller name is required")
    private String sellerName;

    private String sellerType;
    private UUID sellerUserId;

    @NotBlank(message = "Buyer name is required")
    private String buyerName;

    private UUID buyerUserId;

    @NotBlank(message = "Agent name is required")
    private String agentName;

    private String agentType;

    @NotNull(message = "Agent user ID is required")
    private UUID agentUserId;

    @NotNull(message = "Sale amount is required")
    private BigDecimal saleAmount;

    private String salePriceReference;

    @NotNull(message = "Brokerage amount is required")
    private BigDecimal brokerageAmount;

    private String brokeragePriceReference;
    private String escrowReferences;
    private String moneyFlowAuditTrail;

    public CreateSaleTransactionRequest() {}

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

    public BigDecimal getSaleAmount() { return saleAmount; }
    public void setSaleAmount(BigDecimal saleAmount) { this.saleAmount = saleAmount; }

    public String getSalePriceReference() { return salePriceReference; }
    public void setSalePriceReference(String salePriceReference) { this.salePriceReference = salePriceReference; }

    public BigDecimal getBrokerageAmount() { return brokerageAmount; }
    public void setBrokerageAmount(BigDecimal brokerageAmount) { this.brokerageAmount = brokerageAmount; }

    public String getBrokeragePriceReference() { return brokeragePriceReference; }
    public void setBrokeragePriceReference(String brokeragePriceReference) { this.brokeragePriceReference = brokeragePriceReference; }

    public String getEscrowReferences() { return escrowReferences; }
    public void setEscrowReferences(String escrowReferences) { this.escrowReferences = escrowReferences; }

    public String getMoneyFlowAuditTrail() { return moneyFlowAuditTrail; }
    public void setMoneyFlowAuditTrail(String moneyFlowAuditTrail) { this.moneyFlowAuditTrail = moneyFlowAuditTrail; }
}
