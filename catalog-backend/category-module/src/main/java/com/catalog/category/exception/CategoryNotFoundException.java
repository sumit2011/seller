package com.catalog.category.exception;

import com.catalog.common.exception.ResourceNotFoundException;

import java.util.UUID;

/**
 * Exception thrown when a category is not found
 */
public class CategoryNotFoundException extends ResourceNotFoundException {

    public CategoryNotFoundException(String field, Object value) {
        super("Category", field, value);
    }

    public CategoryNotFoundException(UUID id) {
        super("Category", "id", id);
    }

    public CategoryNotFoundException(UUID storeId, String slug) {
        super("Category", "slug", slug + " in store " + storeId);
    }
}
