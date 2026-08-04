package com.catalog.seller.validation;

import com.catalog.seller.dto.SellerRequest;
import com.catalog.seller.repository.SellerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Validator for seller-related business logic
 */
@Component
@RequiredArgsConstructor
public class SellerValidator {

    private final SellerRepository sellerRepository;

    /**
     * Validate seller creation request
     */
    public void validateCreate(SellerRequest request) {
        // Additional business validation can be added here
        // For example: checking if business name is unique, etc.
    }

    /**
     * Validate seller update request
     */
    public void validateUpdate(SellerRequest request) {
        // Additional business validation can be added here
    }
}
