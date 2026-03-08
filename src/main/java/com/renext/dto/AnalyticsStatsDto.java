package com.renext.dto;

public class AnalyticsStatsDto {

    private long totalReRecords;
    private long activeOwnershipRecords;
    private long pendingSaleTransactions;
    private long approvedSaleTransactions;
    private long pendingRentalTransactions;
    private long pendingDisputes;
    private long pendingProjects;
    private long myPendingActions;

    public AnalyticsStatsDto() {}

    public AnalyticsStatsDto(long totalReRecords, long activeOwnershipRecords,
                              long pendingSaleTransactions, long approvedSaleTransactions,
                              long pendingRentalTransactions, long pendingDisputes,
                              long pendingProjects, long myPendingActions) {
        this.totalReRecords = totalReRecords;
        this.activeOwnershipRecords = activeOwnershipRecords;
        this.pendingSaleTransactions = pendingSaleTransactions;
        this.approvedSaleTransactions = approvedSaleTransactions;
        this.pendingRentalTransactions = pendingRentalTransactions;
        this.pendingDisputes = pendingDisputes;
        this.pendingProjects = pendingProjects;
        this.myPendingActions = myPendingActions;
    }

    public long getTotalReRecords() { return totalReRecords; }
    public void setTotalReRecords(long totalReRecords) { this.totalReRecords = totalReRecords; }

    public long getActiveOwnershipRecords() { return activeOwnershipRecords; }
    public void setActiveOwnershipRecords(long activeOwnershipRecords) { this.activeOwnershipRecords = activeOwnershipRecords; }

    public long getPendingSaleTransactions() { return pendingSaleTransactions; }
    public void setPendingSaleTransactions(long pendingSaleTransactions) { this.pendingSaleTransactions = pendingSaleTransactions; }

    public long getApprovedSaleTransactions() { return approvedSaleTransactions; }
    public void setApprovedSaleTransactions(long approvedSaleTransactions) { this.approvedSaleTransactions = approvedSaleTransactions; }

    public long getPendingRentalTransactions() { return pendingRentalTransactions; }
    public void setPendingRentalTransactions(long pendingRentalTransactions) { this.pendingRentalTransactions = pendingRentalTransactions; }

    public long getPendingDisputes() { return pendingDisputes; }
    public void setPendingDisputes(long pendingDisputes) { this.pendingDisputes = pendingDisputes; }

    public long getPendingProjects() { return pendingProjects; }
    public void setPendingProjects(long pendingProjects) { this.pendingProjects = pendingProjects; }

    public long getMyPendingActions() { return myPendingActions; }
    public void setMyPendingActions(long myPendingActions) { this.myPendingActions = myPendingActions; }
}
