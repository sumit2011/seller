package com.catalog.auth.exception;

import com.catalog.common.exception.AuthenticationException;

/**
 * Custom authentication exception
 */
public class AuthException extends AuthenticationException {

    public AuthException(String message) {
        super("AUTH_ERROR", message);
    }

    public AuthException(String message, Throwable cause) {
        super("AUTH_ERROR", message, cause);
    }
}
