package com.catalog.catalog.exception;

import com.catalog.common.exception.ResourceNotFoundException;

import java.util.UUID;

/**
 * Exception thrown when a store is not found
 */
public class StoreNotFoundException extends ResourceNotFoundException {

    public StoreNotFoundException(String field, Object value) {
        super("Store", field, value);
    }

    public StoreNotFoundException(UUID id) {
        super("Store", "id", id);
    }

    public StoreNotFoundException(String slug) {
        super("Store", "slug", slug);
    }
}
