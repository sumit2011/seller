package com.catalog.seller.exception;

import com.catalog.common.exception.BusinessException;

import java.util.UUID;

/**
 * Exception thrown when a seller already exists
 */
public class SellerAlreadyExistsException extends BusinessException {

    public SellerAlreadyExistsException(String message) {
        super("SELLER_ALREADY_EXISTS", message);
    }

    public SellerAlreadyExistsException(UUID userId) {
        super("SELLER_ALREADY_EXISTS", "Seller already exists for user ID: " + userId);
    }
}
