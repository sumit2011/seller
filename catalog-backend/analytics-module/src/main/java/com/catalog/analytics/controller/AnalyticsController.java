package com.catalog.analytics.controller;

import com.catalog.analytics.dto.DashboardStatsResponse;
import com.catalog.analytics.dto.RevenueStatsResponse;
import com.catalog.analytics.dto.TopProductResponse;
import com.catalog.analytics.service.AnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * REST controller for analytics operations
 */
@Tag(name = "Analytics", description = "Analytics and reporting APIs")
@RestController
@RequestMapping("/api/v1/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @Operation(summary = "Get dashboard statistics")
    @GetMapping("/dashboard/store/{storeId}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<DashboardStatsResponse> getDashboardStats(
            @Parameter(description = "Store ID") @PathVariable UUID storeId) {
        DashboardStatsResponse response = analyticsService.getDashboardStats(storeId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get revenue statistics for date range")
    @GetMapping("/revenue/store/{storeId}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<List<RevenueStatsResponse>> getRevenueStats(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Start date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @Parameter(description = "End date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<RevenueStatsResponse> response = analyticsService.getRevenueStats(storeId, startDate, endDate);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get top products by revenue")
    @GetMapping("/top-products/store/{storeId}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<List<TopProductResponse>> getTopProducts(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Limit") @RequestParam(defaultValue = "10") int limit) {
        List<TopProductResponse> response = analyticsService.getTopProducts(storeId, limit);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get visitor count")
    @GetMapping("/visitors/store/{storeId}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<Long> getVisitorCount(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Start date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @Parameter(description = "End date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        Long response = analyticsService.getVisitorCount(storeId, startDate, endDate);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get conversion rate")
    @GetMapping("/conversion-rate/store/{storeId}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<BigDecimal> getConversionRate(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Start date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @Parameter(description = "End date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        BigDecimal response = analyticsService.getConversionRate(storeId, startDate, endDate);
        return ResponseEntity.ok(response);
    }
}
