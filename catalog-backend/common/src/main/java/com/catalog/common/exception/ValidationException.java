package com.catalog.common.exception;

import com.catalog.common.dto.ValidationError;
import lombok.Getter;

import java.util.List;

/**
 * Exception thrown when validation fails
 */
@Getter
public class ValidationException extends RuntimeException {

    private final String errorCode;
    private final List<ValidationError> errors;

    public ValidationException(String errorCode, String message, List<ValidationError> errors) {
        super(message);
        this.errorCode = errorCode;
        this.errors = errors;
    }

    public ValidationException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
        this.errors = List.of();
    }

    public static ValidationException of(String errorCode, String message, List<ValidationError> errors) {
        return new ValidationException(errorCode, message, errors);
    }

    public static ValidationException of(String errorCode, String message) {
        return new ValidationException(errorCode, message);
    }
}
