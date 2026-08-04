package com.catalog.order.dto;

import com.catalog.common.constant.OrderStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * DTO for order creation request
 */
@Builder
public record OrderRequest(
        @NotBlank(message = "Customer name is required")
        @Size(max = 255, message = "Customer name must not exceed 255 characters")
        String customerName,

        @Email(message = "Invalid email format")
        @Size(max = 255, message = "Customer email must not exceed 255 characters")
        String customerEmail,

        @Pattern(regexp = "^$|^\\+?[0-9]{10,15}$", message = "Invalid phone number format")
        String customerPhone,

        @NotBlank(message = "Shipping address is required")
        String shippingAddress,

        @Size(max = 100, message = "City must not exceed 100 characters")
        String city,

        @Size(max = 100, message = "State must not exceed 100 characters")
        String state,

        @Size(max = 100, message = "Country must not exceed 100 characters")
        String country,

        @Pattern(regexp = "^$|^\\w{5,20}$", message = "Invalid postal code format")
        String postalCode,

        @NotNull(message = "Order items are required")
        @NotEmpty(message = "Order items cannot be empty")
        @Valid
        List<OrderItemRequest> items,

        @DecimalMin(value = "0.00", message = "Tax amount must be non-negative")
        @Digits(integer = 8, fraction = 2, message = "Tax amount must have up to 8 integer digits and 2 decimal digits")
        BigDecimal taxAmount,

        @DecimalMin(value = "0.00", message = "Shipping amount must be non-negative")
        @Digits(integer = 8, fraction = 2, message = "Shipping amount must have up to 8 integer digits and 2 decimal digits")
        BigDecimal shippingAmount,

        @DecimalMin(value = "0.00", message = "Discount amount must be non-negative")
        @Digits(integer = 8, fraction = 2, message = "Discount amount must have up to 8 integer digits and 2 decimal digits")
        BigDecimal discountAmount,

        String notes
) {
}
