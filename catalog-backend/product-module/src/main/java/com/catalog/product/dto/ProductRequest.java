package com.catalog.product.dto;

import com.catalog.common.constant.ProductStatus;
import jakarta.validation.constraints.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * DTO for product creation request
 */
@Builder
public record ProductRequest(
        @NotBlank(message = "Product name is required")
        @Size(max = 255, message = "Product name must not exceed 255 characters")
        String name,

        @NotBlank(message = "Slug is required")
        @Size(max = 255, message = "Slug must not exceed 255 characters")
        @Pattern(regexp = "^[a-z0-9-]+$", message = "Slug must contain only lowercase letters, numbers, and hyphens")
        String slug,

        String description,

        @NotBlank(message = "SKU is required")
        @Size(max = 100, message = "SKU must not exceed 100 characters")
        String sku,

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.01", message = "Price must be greater than 0")
        @Digits(integer = 8, fraction = 2, message = "Price must have up to 8 integer digits and 2 decimal digits")
        BigDecimal price,

        @DecimalMin(value = "0.01", message = "Compare at price must be greater than 0")
        @Digits(integer = 8, fraction = 2, message = "Compare at price must have up to 8 integer digits and 2 decimal digits")
        BigDecimal compareAtPrice,

        @DecimalMin(value = "0.00", message = "Cost price must be non-negative")
        @Digits(integer = 8, fraction = 2, message = "Cost price must have up to 8 integer digits and 2 decimal digits")
        BigDecimal costPrice,

        @Min(value = 0, message = "Quantity must be non-negative")
        Integer quantity,

        @DecimalMin(value = "0.00", message = "Weight must be non-negative")
        @Digits(integer = 8, fraction = 2, message = "Weight must have up to 8 integer digits and 2 decimal digits")
        BigDecimal weight,

        @DecimalMin(value = "0.00", message = "Length must be non-negative")
        @Digits(integer = 8, fraction = 2, message = "Length must have up to 8 integer digits and 2 decimal digits")
        BigDecimal length,

        @DecimalMin(value = "0.00", message = "Width must be non-negative")
        @Digits(integer = 8, fraction = 2, message = "Width must have up to 8 integer digits and 2 decimal digits")
        BigDecimal width,

        @DecimalMin(value = "0.00", message = "Height must be non-negative")
        @Digits(integer = 8, fraction = 2, message = "Height must have up to 8 integer digits and 2 decimal digits")
        BigDecimal height,

        ProductStatus status,

        Boolean isFeatured,

        Boolean isDigital,

        @Pattern(regexp = "^$|^https?://.+", message = "Download URL must be a valid URL")
        String downloadUrl,

        Boolean requiresShipping,

        @Size(max = 50, message = "Tax class must not exceed 50 characters")
        String taxClass,

        @Size(max = 255, message = "Meta title must not exceed 255 characters")
        String metaTitle,

        String metaDescription,

        UUID categoryId
) {
}
