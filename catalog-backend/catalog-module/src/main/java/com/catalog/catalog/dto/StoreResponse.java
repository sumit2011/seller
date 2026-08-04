package com.catalog.catalog.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.Instant;
import java.util.UUID;

/**
 * DTO for store response
 */
public record StoreResponse(
        UUID id,
        UUID sellerId,
        String name,
        String slug,
        String description,
        String logoUrl,
        String bannerUrl,
        String themeColor,
        String customDomain,
        Boolean isActive,
        Boolean isPublic,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant createdAt,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant updatedAt
) {
}
