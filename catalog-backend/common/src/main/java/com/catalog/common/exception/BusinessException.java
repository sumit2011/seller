package com.catalog.common.exception;

import lombok.Getter;

/**
 * Base exception for business logic errors
 */
@Getter
public class BusinessException extends RuntimeException {

    private final String errorCode;

    public BusinessException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public BusinessException(String errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public static BusinessException of(String errorCode, String message) {
        return new BusinessException(errorCode, message);
    }
}
