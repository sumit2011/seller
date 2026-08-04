package com.catalog.analytics.dto;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * DTO for dashboard statistics response
 */
public record DashboardStatsResponse(
        UUID storeId,
        Long totalOrders,
        Long totalProducts,
        BigDecimal totalRevenue,
        Long activeProducts,
        Long pendingOrders,
        Long shippedOrders,
        BigDecimal averageOrderValue
) {
}
