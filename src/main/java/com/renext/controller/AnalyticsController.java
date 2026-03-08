package com.renext.controller;

import com.renext.dto.AnalyticsStatsDto;
import com.renext.dto.ApiResponse;
import com.renext.dto.ApprovalWorkflowStepDto;
import com.renext.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired private AnalyticsService analyticsService;

    @GetMapping("/dashboard-stats")
    public ResponseEntity<ApiResponse<AnalyticsStatsDto>> getDashboardStats() {
        return ResponseEntity.ok(ApiResponse.success(analyticsService.getDashboardStats()));
    }

    @GetMapping("/my-pending-actions")
    public ResponseEntity<ApiResponse<List<ApprovalWorkflowStepDto>>> getMyPendingActions() {
        return ResponseEntity.ok(ApiResponse.success(analyticsService.getMyPendingActions()));
    }

    @GetMapping("/market-trends")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getMarketTrends(
            @RequestParam(required = false) String district,
            @RequestParam(defaultValue = "6") int months) {
        return ResponseEntity.ok(ApiResponse.success(analyticsService.getMarketTrends(district, months)));
    }
}
