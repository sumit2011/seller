package com.catalog.category.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.Instant;
import java.util.UUID;

/**
 * DTO for category response
 */
public record CategoryResponse(
        UUID id,
        UUID storeId,
        String name,
        String slug,
        String description,
        UUID parentId,
        String imageUrl,
        Integer displayOrder,
        Boolean isActive,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant createdAt,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant updatedAt
) {
}
