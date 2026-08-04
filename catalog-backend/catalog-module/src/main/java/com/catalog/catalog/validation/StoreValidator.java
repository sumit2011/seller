package com.catalog.catalog.validation;

import com.catalog.catalog.dto.StoreRequest;
import com.catalog.catalog.repository.StoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Validator for store-related business logic
 */
@Component
@RequiredArgsConstructor
public class StoreValidator {

    private final StoreRepository storeRepository;

    /**
     * Validate store creation request
     */
    public void validateCreate(StoreRequest request) {
        // Additional business validation can be added here
        // For example: checking if slug is unique, etc.
    }

    /**
     * Validate store update request
     */
    public void validateUpdate(StoreRequest request) {
        // Additional business validation can be added here
    }
}
