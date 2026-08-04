package com.catalog.notification.dto;

import java.time.Instant;

/**
 * DTO for notification response
 */
public record NotificationResponse(
        String notificationId,
        String recipient,
        String subject,
        String status,
        Instant sentAt,
        String errorMessage
) {
}
