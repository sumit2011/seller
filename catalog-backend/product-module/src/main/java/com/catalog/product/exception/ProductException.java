package com.catalog.product.exception;

import com.catalog.common.exception.AuthenticationException;

/**
 * Custom exception for product-specific errors
 */
public class ProductException extends AuthenticationException {

    public ProductException(String message) {
        super("PRODUCT_ERROR", message);
    }

    public ProductException(String code, String message) {
        super(code, message);
    }
}
