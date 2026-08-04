package com.catalog.order.exception;

import com.catalog.common.exception.BusinessException;

import java.util.UUID;

/**
 * Exception thrown when an order already exists
 */
public class OrderAlreadyExistsException extends BusinessException {

    public OrderAlreadyExistsException(String message) {
        super("ORDER_ALREADY_EXISTS", message);
    }

    public OrderAlreadyExistsException(UUID storeId, String orderNumber) {
        super("ORDER_ALREADY_EXISTS", "Order already exists with order number: " + orderNumber + " in store: " + storeId);
    }
}
