package com.catalog.catalog.exception;

import com.catalog.common.exception.AuthenticationException;

/**
 * Custom exception for store-specific errors
 */
public class StoreException extends AuthenticationException {

    public StoreException(String message) {
        super("STORE_ERROR", message);
    }

    public StoreException(String code, String message) {
        super(code, message);
    }
}
