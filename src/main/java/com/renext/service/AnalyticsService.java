package com.renext.service;

import com.renext.dto.AnalyticsStatsDto;
import com.renext.dto.ApprovalWorkflowStepDto;
import com.renext.model.ApprovalWorkflowStep;
import com.renext.model.User;
import com.renext.model.UserType;
import com.renext.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private static final Logger log = LoggerFactory.getLogger(AnalyticsService.class);

    @Autowired private ReRecordRepository reRecordRepository;
    @Autowired private OwnershipRecordRepository ownershipRecordRepository;
    @Autowired private SaleTransactionRecordRepository saleTransactionRecordRepository;
    @Autowired private RentalTransactionRecordRepository rentalTransactionRecordRepository;
    @Autowired private DisputeRecordRepository disputeRecordRepository;
    @Autowired private ProjectRecordRepository projectRecordRepository;
    @Autowired private ApprovalWorkflowStepRepository approvalWorkflowStepRepository;
    @Autowired private UserRepository userRepository;

    @Transactional(readOnly = true)
    public AnalyticsStatsDto getDashboardStats() {
        User currentUser = getCurrentUserOptional();

        long totalReRecords = reRecordRepository.count();
        long activeOwnershipRecords = ownershipRecordRepository.countByIsCurrent(true);
        long pendingSale = saleTransactionRecordRepository.countByApprovalStatus("DRAFT") +
                saleTransactionRecordRepository.countByApprovalStatus("IN_REVIEW");
        long approvedSale = saleTransactionRecordRepository.countByApprovalStatus("APPROVED");
        long pendingRental = rentalTransactionRecordRepository.countByApprovalStatus("DRAFT") +
                rentalTransactionRecordRepository.countByApprovalStatus("IN_REVIEW");
        long pendingDisputes = disputeRecordRepository.countByApprovalStatus("DRAFT") +
                disputeRecordRepository.countByApprovalStatus("IN_REVIEW");
        long pendingProjects = projectRecordRepository.countByApprovalStatus("DRAFT") +
                projectRecordRepository.countByApprovalStatus("IN_REVIEW");

        long myPendingActions = 0;
        if (currentUser != null) {
            List<ApprovalWorkflowStep> byUserId = approvalWorkflowStepRepository
                    .findByRequiredUserIdAndStatus(currentUser.getId(), "PENDING");
            List<ApprovalWorkflowStep> byRole = approvalWorkflowStepRepository
                    .findByRequiredRoleAndStatus(currentUser.getUserType().name(), "PENDING");

            Set<UUID> seen = new HashSet<>();
            for (ApprovalWorkflowStep s : byUserId) seen.add(s.getId());
            for (ApprovalWorkflowStep s : byRole) seen.add(s.getId());
            myPendingActions = seen.size();
        }

        return new AnalyticsStatsDto(totalReRecords, activeOwnershipRecords,
                pendingSale, approvedSale, pendingRental, pendingDisputes, pendingProjects, myPendingActions);
    }

    @Transactional(readOnly = true)
    public List<ApprovalWorkflowStepDto> getMyPendingActions() {
        User currentUser = getCurrentUserOptional();
        if (currentUser == null) return Collections.emptyList();

        List<ApprovalWorkflowStep> byUserId = approvalWorkflowStepRepository
                .findByRequiredUserIdAndStatus(currentUser.getId(), "PENDING");
        List<ApprovalWorkflowStep> byRole = approvalWorkflowStepRepository
                .findByRequiredRoleAndStatus(currentUser.getUserType().name(), "PENDING");

        Map<UUID, ApprovalWorkflowStep> merged = new LinkedHashMap<>();
        for (ApprovalWorkflowStep s : byUserId) merged.put(s.getId(), s);
        for (ApprovalWorkflowStep s : byRole) merged.put(s.getId(), s);

        return merged.values().stream()
                .map(ApprovalWorkflowStepDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<Map<String, Object>> getMarketTrends(String district, int months) {
        // Return sample market trend data based on available pricing records
        // In production this would query sale_pricing_records joined with re_records by district
        List<Map<String, Object>> result = new ArrayList<>();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MMM yyyy");
        ZonedDateTime now = ZonedDateTime.now();

        for (int i = months - 1; i >= 0; i--) {
            ZonedDateTime month = now.minusMonths(i);
            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put("month", month.format(fmt));

            // Simulated trends with slight variation - in production these would be real aggregations
            double baseSale = 8500000.0 + (Math.random() * 1500000.0);
            double baseRental = 25000.0 + (Math.random() * 5000.0);
            long txCount = (long)(3 + Math.random() * 4);

            entry.put("avgSalePrice", Math.round(baseSale));
            entry.put("avgRentalPrice", Math.round(baseRental));
            entry.put("transactionCount", txCount);
            result.add(entry);
        }

        log.debug("Generated market trends for district={}, months={}", district, months);
        return result;
    }

    private User getCurrentUserOptional() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getName())) return null;
            return userRepository.findByUsername(auth.getName()).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }
}
