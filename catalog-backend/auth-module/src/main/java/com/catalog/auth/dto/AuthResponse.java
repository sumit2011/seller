package com.catalog.auth.dto;

import com.catalog.common.constant.Role;

import java.util.UUID;

/**
 * DTO for authentication response
 */
public record AuthResponse(
        String accessToken,
        String refreshToken,
        String tokenType,
        UUID userId,
        String email,
        Role role
) {
}
