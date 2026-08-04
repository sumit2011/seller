package com.catalog.auth.exception;

import com.catalog.common.exception.BusinessException;

/**
 * Exception thrown when user already exists
 */
public class UserAlreadyExistsException extends BusinessException {

    public UserAlreadyExistsException(String message) {
        super("USER_EXISTS", message);
    }
}
