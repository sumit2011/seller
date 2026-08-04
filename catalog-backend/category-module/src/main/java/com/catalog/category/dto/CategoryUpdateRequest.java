package com.catalog.category.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.util.UUID;

/**
 * DTO for category update request (all fields optional)
 */
@Builder
public record CategoryUpdateRequest(
        @Size(max = 255, message = "Category name must not exceed 255 characters")
        String name,

        String description,

        UUID parentId,

        @Pattern(regexp = "^$|^https?://.+", message = "Image URL must be a valid URL")
        String imageUrl,

        Integer displayOrder,

        Boolean isActive
) {
}
