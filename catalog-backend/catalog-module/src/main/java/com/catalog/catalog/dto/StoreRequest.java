package com.catalog.catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

/**
 * DTO for store creation request
 */
@Builder
public record StoreRequest(
        @NotBlank(message = "Store name is required")
        @Size(max = 255, message = "Store name must not exceed 255 characters")
        String name,

        @NotBlank(message = "Slug is required")
        @Size(max = 255, message = "Slug must not exceed 255 characters")
        @Pattern(regexp = "^[a-z0-9-]+$", message = "Slug must contain only lowercase letters, numbers, and hyphens")
        String slug,

        String description,

        @Pattern(regexp = "^$|^https?://.+", message = "Logo URL must be a valid URL")
        String logoUrl,

        @Pattern(regexp = "^$|^https?://.+", message = "Banner URL must be a valid URL")
        String bannerUrl,

        @Pattern(regexp = "^$|^#[0-9A-Fa-f]{6}$", message = "Theme color must be a valid hex color")
        String themeColor,

        @Pattern(regexp = "^$|^[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "Custom domain must be a valid domain")
        String customDomain
) {
}
