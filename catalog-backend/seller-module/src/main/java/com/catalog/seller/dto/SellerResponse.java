package com.catalog.seller.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.Instant;
import java.util.UUID;

/**
 * DTO for seller response
 */
public record SellerResponse(
        UUID id,
        UUID userId,
        String businessName,
        String contactEmail,
        String contactPhone,
        String address,
        String city,
        String state,
        String country,
        String postalCode,
        String taxId,
        Boolean isActive,
        Boolean isVerified,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant verificationDate,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant createdAt,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
        Instant updatedAt
) {
}
