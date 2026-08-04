package com.catalog.seller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

/**
 * DTO for seller creation/update request
 */
@Builder
public record SellerRequest(
        @NotBlank(message = "Business name is required")
        @Size(max = 255, message = "Business name must not exceed 255 characters")
        String businessName,

        @NotBlank(message = "Contact email is required")
        @Email(message = "Invalid email format")
        @Size(max = 255, message = "Contact email must not exceed 255 characters")
        String contactEmail,

        @Pattern(regexp = "^$|^\\+?[0-9]{10,15}$", message = "Invalid phone number format")
        String contactPhone,

        String address,

        @Size(max = 100, message = "City must not exceed 100 characters")
        String city,

        @Size(max = 100, message = "State must not exceed 100 characters")
        String state,

        @Size(max = 100, message = "Country must not exceed 100 characters")
        String country,

        @Pattern(regexp = "^$|^\\w{5,20}$", message = "Invalid postal code format")
        String postalCode,

        @Pattern(regexp = "^$|^\\w{5,50}$", message = "Invalid tax ID format")
        String taxId
) {
}
