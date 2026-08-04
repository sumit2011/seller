package com.catalog.order.dto;

import jakarta.validation.constraints.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * DTO for order item request
 */
@Builder
public record OrderItemRequest(
        @NotNull(message = "Product ID is required")
        UUID productId,

        @NotBlank(message = "Product name is required")
        @Size(max = 255, message = "Product name must not exceed 255 characters")
        String productName,

        @NotBlank(message = "Product SKU is required")
        @Size(max = 100, message = "Product SKU must not exceed 100 characters")
        String productSku,

        @NotNull(message = "Quantity is required")
        @Min(value = 1, message = "Quantity must be at least 1")
        Integer quantity,

        @NotNull(message = "Unit price is required")
        @DecimalMin(value = "0.01", message = "Unit price must be greater than 0")
        @Digits(integer = 8, fraction = 2, message = "Unit price must have up to 8 integer digits and 2 decimal digits")
        BigDecimal unitPrice
) {
}
