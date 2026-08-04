package com.catalog.notification.controller;

import com.catalog.common.dto.ApiResponse;
import com.catalog.notification.dto.EmailRequest;
import com.catalog.notification.dto.NotificationResponse;
import com.catalog.notification.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for notification operations
 */
@Tag(name = "Notification", description = "Notification management APIs")
@RestController
@RequestMapping("/api/v1/notification")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @Operation(summary = "Send a notification")
    @PostMapping("/send")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<NotificationResponse>> sendNotification(
            @Valid @RequestBody EmailRequest request) {
        NotificationResponse response = notificationService.sendNotification(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Notification sent successfully"));
    }

    @Operation(summary = "Queue a notification")
    @PostMapping("/queue")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> queueNotification(
            @Valid @RequestBody EmailRequest request) {
        notificationService.queueNotification(request);
        return ResponseEntity.ok(ApiResponse.success(null, "Notification queued successfully"));
    }

    @Operation(summary = "Send order confirmation")
    @PostMapping("/order-confirmation")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<NotificationResponse>> sendOrderConfirmation(
            @Parameter(description = "Recipient email") @RequestParam String to,
            @Parameter(description = "Order number") @RequestParam String orderNumber,
            @Parameter(description = "Customer name") @RequestParam String customerName) {
        NotificationResponse response = notificationService.sendOrderConfirmation(to, orderNumber, customerName);
        return ResponseEntity.ok(ApiResponse.success(response, "Order confirmation sent successfully"));
    }

    @Operation(summary = "Send order status update")
    @PostMapping("/order-status")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<NotificationResponse>> sendOrderStatusUpdate(
            @Parameter(description = "Recipient email") @RequestParam String to,
            @Parameter(description = "Order number") @RequestParam String orderNumber,
            @Parameter(description = "Order status") @RequestParam String status,
            @Parameter(description = "Customer name") @RequestParam String customerName) {
        NotificationResponse response = notificationService.sendOrderStatusUpdate(to, orderNumber, status, customerName);
        return ResponseEntity.ok(ApiResponse.success(response, "Order status update sent successfully"));
    }

    @Operation(summary = "Send seller verification")
    @PostMapping("/seller-verification")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<NotificationResponse>> sendSellerVerification(
            @Parameter(description = "Recipient email") @RequestParam String to,
            @Parameter(description = "Seller name") @RequestParam String sellerName,
            @Parameter(description = "Verification link") @RequestParam String verificationLink) {
        NotificationResponse response = notificationService.sendSellerVerification(to, sellerName, verificationLink);
        return ResponseEntity.ok(ApiResponse.success(response, "Seller verification sent successfully"));
    }

    @Operation(summary = "Send password reset")
    @PostMapping("/password-reset")
    public ResponseEntity<ApiResponse<NotificationResponse>> sendPasswordReset(
            @Parameter(description = "Recipient email") @RequestParam String to,
            @Parameter(description = "Reset link") @RequestParam String resetLink,
            @Parameter(description = "User name") @RequestParam String userName) {
        NotificationResponse response = notificationService.sendPasswordReset(to, resetLink, userName);
        return ResponseEntity.ok(ApiResponse.success(response, "Password reset sent successfully"));
    }

    @Operation(summary = "Send welcome email")
    @PostMapping("/welcome")
    public ResponseEntity<ApiResponse<NotificationResponse>> sendWelcomeEmail(
            @Parameter(description = "Recipient email") @RequestParam String to,
            @Parameter(description = "User name") @RequestParam String userName) {
        NotificationResponse response = notificationService.sendWelcomeEmail(to, userName);
        return ResponseEntity.ok(ApiResponse.success(response, "Welcome email sent successfully"));
    }
}
