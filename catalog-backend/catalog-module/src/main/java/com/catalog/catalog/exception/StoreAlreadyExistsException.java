package com.catalog.catalog.exception;

import com.catalog.common.exception.BusinessException;

import java.util.UUID;

/**
 * Exception thrown when a store already exists
 */
public class StoreAlreadyExistsException extends BusinessException {

    public StoreAlreadyExistsException(UUID sellerId) {
        super("STORE_ALREADY_EXISTS", "Store already exists for seller ID: " + sellerId);
    }

    public StoreAlreadyExistsException(String slug, boolean isSlug) {
        super("STORE_ALREADY_EXISTS", "Store already exists with slug: " + slug);
    }
}
