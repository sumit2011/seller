package com.catalog.category.exception;

import com.catalog.common.exception.BusinessException;

import java.util.UUID;

/**
 * Exception thrown when a category already exists
 */
public class CategoryAlreadyExistsException extends BusinessException {

    public CategoryAlreadyExistsException(String message) {
        super("CATEGORY_ALREADY_EXISTS", message);
    }

    public CategoryAlreadyExistsException(UUID storeId, String slug) {
        super("CATEGORY_ALREADY_EXISTS", "Category already exists with slug: " + slug + " in store: " + storeId);
    }
}
