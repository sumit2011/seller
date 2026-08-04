package com.catalog.seller.exception;

import com.catalog.common.exception.ResourceNotFoundException;

import java.util.UUID;

/**
 * Exception thrown when a seller is not found
 */
public class SellerNotFoundException extends ResourceNotFoundException {

    public SellerNotFoundException(String field, Object value) {
        super("Seller", field, value);
    }

    public SellerNotFoundException(UUID id) {
        super("Seller", "id", id);
    }

    public SellerNotFoundException(UUID userId, boolean isUserIdFlag) {
        super("Seller", "userId", userId);
    }
}
