package com.catalog.notification.service;

import com.catalog.notification.dto.EmailRequest;
import com.catalog.notification.dto.NotificationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Service for notification operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final EmailService emailService;
    private final RedisTemplate<String, Object> redisTemplate;

    /**
     * Send notification immediately
     */
    public NotificationResponse sendNotification(EmailRequest request) {
        log.info("Sending notification to: {}", request.to());

        String notificationId = UUID.randomUUID().toString();
        Instant sentAt = Instant.now();

        try {
            emailService.sendEmail(request);

            return new NotificationResponse(
                    notificationId,
                    request.to(),
                    request.subject(),
                    "SENT",
                    sentAt,
                    null
            );
        } catch (Exception e) {
            log.error("Failed to send notification to: {}", request.to(), e);
            return new NotificationResponse(
                    notificationId,
                    request.to(),
                    request.subject(),
                    "FAILED",
                    sentAt,
                    e.getMessage()
            );
        }
    }

    /**
     * Queue notification for later processing
     */
    public void queueNotification(EmailRequest request) {
        log.info("Queueing notification for: {}", request.to());

        String notificationId = UUID.randomUUID().toString();
        String queueKey = "notification:queue:" + notificationId;

        redisTemplate.opsForValue().set(queueKey, request, 24, TimeUnit.HOURS);
    }

    /**
     * Send order confirmation email
     */
    public NotificationResponse sendOrderConfirmation(String to, String orderNumber, String customerName) {
        EmailRequest request = EmailRequest.builder()
                .to(to)
                .subject("Order Confirmation - " + orderNumber)
                .templateName("order-confirmation")
                .templateVariables(Map.of(
                        "orderNumber", orderNumber,
                        "customerName", customerName,
                        "year", java.time.Year.now().getValue()
                ))
                .build();

        return sendNotification(request);
    }

    /**
     * Send order status update email
     */
    public NotificationResponse sendOrderStatusUpdate(String to, String orderNumber, String status, String customerName) {
        EmailRequest request = EmailRequest.builder()
                .to(to)
                .subject("Order Status Update - " + orderNumber)
                .templateName("order-status-update")
                .templateVariables(Map.of(
                        "orderNumber", orderNumber,
                        "status", status,
                        "customerName", customerName,
                        "year", java.time.Year.now().getValue()
                ))
                .build();

        return sendNotification(request);
    }

    /**
     * Send seller verification email
     */
    public NotificationResponse sendSellerVerification(String to, String sellerName, String verificationLink) {
        EmailRequest request = EmailRequest.builder()
                .to(to)
                .subject("Verify Your Seller Account")
                .templateName("seller-verification")
                .templateVariables(Map.of(
                        "sellerName", sellerName,
                        "verificationLink", verificationLink,
                        "year", java.time.Year.now().getValue()
                ))
                .build();

        return sendNotification(request);
    }

    /**
     * Send password reset email
     */
    public NotificationResponse sendPasswordReset(String to, String resetLink, String userName) {
        EmailRequest request = EmailRequest.builder()
                .to(to)
                .subject("Reset Your Password")
                .templateName("password-reset")
                .templateVariables(Map.of(
                        "userName", userName,
                        "resetLink", resetLink,
                        "year", java.time.Year.now().getValue()
                ))
                .build();

        return sendNotification(request);
    }

    /**
     * Send welcome email
     */
    public NotificationResponse sendWelcomeEmail(String to, String userName) {
        EmailRequest request = EmailRequest.builder()
                .to(to)
                .subject("Welcome to Product Catalogue")
                .templateName("welcome")
                .templateVariables(Map.of(
                        "userName", userName,
                        "year", java.time.Year.now().getValue()
                ))
                .build();

        return sendNotification(request);
    }
}
