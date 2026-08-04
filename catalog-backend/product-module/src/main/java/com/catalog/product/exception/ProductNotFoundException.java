package com.catalog.product.exception;

import com.catalog.common.exception.ResourceNotFoundException;

import java.util.UUID;

/**
 * Exception thrown when a product is not found
 */
public class ProductNotFoundException extends ResourceNotFoundException {

    public ProductNotFoundException(String field, Object value) {
        super("Product", field, value);
    }

    public ProductNotFoundException(UUID id) {
        super("Product", "id", id);
    }

    public ProductNotFoundException(UUID storeId, String slug) {
        super("Product", "slug", slug + " in store " + storeId);
    }
}
