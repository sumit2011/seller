package com.catalog.analytics.dto;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * DTO for top product response
 */
public record TopProductResponse(
        UUID productId,
        String productName,
        String productSku,
        Long totalSold,
        BigDecimal totalRevenue
) {
}
