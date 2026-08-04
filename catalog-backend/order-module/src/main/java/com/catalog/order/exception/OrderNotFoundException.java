package com.catalog.order.exception;

import com.catalog.common.exception.ResourceNotFoundException;

import java.util.UUID;

/**
 * Exception thrown when an order is not found
 */
public class OrderNotFoundException extends ResourceNotFoundException {

    public OrderNotFoundException(String field, Object value) {
        super("Order", field, value);
    }

    public OrderNotFoundException(UUID id) {
        super("Order", "id", id);
    }

    public OrderNotFoundException(UUID storeId, String orderNumber) {
        super("Order", "orderNumber", orderNumber + " in store " + storeId);
    }
}
