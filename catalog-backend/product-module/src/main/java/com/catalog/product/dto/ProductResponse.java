package com.catalog.product.dto;

import com.catalog.common.constant.ProductStatus;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * DTO for product response
 */
public record ProductResponse(
        UUID id,
        UUID storeId,
        UUID categoryId,
        String name,
        String slug,
        String description,
        String sku,
        BigDecimal price,
        BigDecimal compareAtPrice,
        BigDecimal costPrice,
        Integer quantity,
        BigDecimal weight,
        BigDecimal length,
        BigDecimal width,
        BigDecimal height,
        ProductStatus status,
        Boolean isFeatured,
        Boolean isDigital,
        String downloadUrl,
        Boolean requiresShipping,
        String taxClass,
        String metaTitle,
        String metaDescription,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant createdAt,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant updatedAt
) {
}
