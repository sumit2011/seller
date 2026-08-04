package com.catalog.order.dto;

import com.catalog.common.constant.OrderStatus;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * DTO for order response
 */
public record OrderResponse(
        UUID id,
        UUID storeId,
        String orderNumber,
        String customerName,
        String customerEmail,
        String customerPhone,
        String shippingAddress,
        String city,
        String state,
        String country,
        String postalCode,
        OrderStatus status,
        BigDecimal subtotal,
        BigDecimal taxAmount,
        BigDecimal shippingAmount,
        BigDecimal discountAmount,
        BigDecimal totalAmount,
        String notes,
        String internalNotes,
        List<OrderItemResponse> items,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant createdAt,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant updatedAt
) {
}
