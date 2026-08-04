package com.catalog.seller.exception;

import com.catalog.common.exception.AuthenticationException;

/**
 * Custom exception for seller-specific errors
 */
public class SellerException extends AuthenticationException {

    public SellerException(String message) {
        super("SELLER_ERROR", message);
    }

    public SellerException(String code, String message) {
        super(code, message);
    }
}
