package com.catalog.catalog.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

/**
 * DTO for store update request (all fields optional)
 */
@Builder
public record StoreUpdateRequest(
        @Size(max = 255, message = "Store name must not exceed 255 characters")
        String name,

        String description,

        @Pattern(regexp = "^$|^https?://.+", message = "Logo URL must be a valid URL")
        String logoUrl,

        @Pattern(regexp = "^$|^https?://.+", message = "Banner URL must be a valid URL")
        String bannerUrl,

        @Pattern(regexp = "^$|^#[0-9A-Fa-f]{6}$", message = "Theme color must be a valid hex color")
        String themeColor,

        @Pattern(regexp = "^$|^[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "Custom domain must be a valid domain")
        String customDomain,

        Boolean isActive,

        Boolean isPublic
) {
}
