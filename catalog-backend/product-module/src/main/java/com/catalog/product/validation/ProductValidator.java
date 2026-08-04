package com.catalog.product.validation;

import com.catalog.product.dto.ProductRequest;
import com.catalog.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Validator for product-related business logic
 */
@Component
@RequiredArgsConstructor
public class ProductValidator {

    private final ProductRepository productRepository;

    /**
     * Validate product creation request
     */
    public void validateCreate(UUID storeId, ProductRequest request) {
        // Additional business validation can be added here
        // For example: checking if category exists in the store, etc.
    }

    /**
     * Validate product update request
     */
    public void validateUpdate(UUID productId, ProductRequest request) {
        // Additional business validation can be added here
    }
}
