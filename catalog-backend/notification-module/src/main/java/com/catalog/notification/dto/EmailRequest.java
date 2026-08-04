package com.catalog.notification.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.util.Map;

/**
 * DTO for email sending request
 */
@Builder
public record EmailRequest(
        @NotBlank(message = "To email is required")
        @Email(message = "Invalid email format")
        String to,

        @NotBlank(message = "Subject is required")
        @Size(max = 255, message = "Subject must not exceed 255 characters")
        String subject,

        @NotBlank(message = "Template name is required")
        String templateName,

        Map<String, Object> templateVariables
) {
}
