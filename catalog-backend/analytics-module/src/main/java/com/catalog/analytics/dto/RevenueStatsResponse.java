package com.catalog.analytics.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * DTO for revenue statistics response
 */
public record RevenueStatsResponse(
        UUID storeId,
        LocalDate date,
        BigDecimal revenue,
        Long orderCount,
        BigDecimal averageOrderValue
) {
}
