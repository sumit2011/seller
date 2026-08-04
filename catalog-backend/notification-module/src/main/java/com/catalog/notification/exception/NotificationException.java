package com.catalog.notification.exception;

import com.catalog.common.exception.AuthenticationException;

/**
 * Custom exception for notification-specific errors
 */
public class NotificationException extends AuthenticationException {

    public NotificationException(String message) {
        super("NOTIFICATION_ERROR", message);
    }

    public NotificationException(String code, String message) {
        super(code, message);
    }
}
