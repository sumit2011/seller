package com.catalog.product.exception;

import com.catalog.common.exception.BusinessException;

import java.util.UUID;

/**
 * Exception thrown when a product already exists
 */
public class ProductAlreadyExistsException extends BusinessException {

    public ProductAlreadyExistsException(String message) {
        super("PRODUCT_ALREADY_EXISTS", message);
    }

    public ProductAlreadyExistsException(UUID storeId, String slug) {
        super("PRODUCT_ALREADY_EXISTS", "Product already exists with slug: " + slug + " in store: " + storeId);
    }

    public ProductAlreadyExistsException(UUID storeId, String sku, boolean bySku) {
        super("PRODUCT_ALREADY_EXISTS", "Product already exists with SKU: " + sku + " in store: " + storeId);
    }
}
