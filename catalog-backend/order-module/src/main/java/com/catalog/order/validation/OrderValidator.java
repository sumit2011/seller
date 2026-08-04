package com.catalog.order.validation;

import com.catalog.order.dto.OrderRequest;
import com.catalog.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Validator for order-related business logic
 */
@Component
@RequiredArgsConstructor
public class OrderValidator {

    private final OrderRepository orderRepository;

    /**
     * Validate order creation request
     */
    public void validateCreate(UUID storeId, OrderRequest request) {
        // Additional business validation can be added here
        // For example: checking if products exist, stock availability, etc.
    }

    /**
     * Validate order update request
     */
    public void validateUpdate(UUID orderId, OrderRequest request) {
        // Additional business validation can be added here
    }
}
