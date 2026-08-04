package com.catalog.auth.dto;

import com.catalog.common.constant.Role;

import java.time.Instant;
import java.util.UUID;

/**
 * DTO for user response
 */
public record UserResponse(
        UUID id,
        String email,
        Role role,
        Instant createdAt,
        Instant updatedAt
) {
}
