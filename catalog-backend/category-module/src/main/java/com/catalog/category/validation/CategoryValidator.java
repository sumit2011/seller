package com.catalog.category.validation;

import com.catalog.category.dto.CategoryRequest;
import com.catalog.category.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Validator for category-related business logic
 */
@Component
@RequiredArgsConstructor
public class CategoryValidator {

    private final CategoryRepository categoryRepository;

    /**
     * Validate category creation request
     */
    public void validateCreate(UUID storeId, CategoryRequest request) {
        // Additional business validation can be added here
        // For example: checking if parent category exists, etc.
    }

    /**
     * Validate category update request
     */
    public void validateUpdate(UUID categoryId, CategoryRequest request) {
        // Additional business validation can be added here
    }
}
