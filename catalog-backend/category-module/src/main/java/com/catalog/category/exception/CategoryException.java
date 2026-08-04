package com.catalog.category.exception;

import com.catalog.common.exception.AuthenticationException;

/**
 * Custom exception for category-specific errors
 */
public class CategoryException extends AuthenticationException {

    public CategoryException(String message) {
        super("CATEGORY_ERROR", message);
    }

    public CategoryException(String code, String message) {
        super(code, message);
    }
}
