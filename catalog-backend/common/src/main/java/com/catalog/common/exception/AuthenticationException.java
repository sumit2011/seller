package com.catalog.common.exception;

import lombok.Getter;

/**
 * Exception thrown for authentication errors
 */
@Getter
public class AuthenticationException extends RuntimeException {

    private final String errorCode;

    public AuthenticationException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public AuthenticationException(String errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public static AuthenticationException of(String errorCode, String message) {
        return new AuthenticationException(errorCode, message);
    }
}
