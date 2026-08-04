# Notification Module

## Overview

The Notification Module handles email notifications for various events in the Product Catalogue SaaS Platform. It supports transactional emails, marketing emails, and notification queuing using Redis.

## Features

- **Email Sending**
  - Send emails using Thymeleaf templates
  - Support for HTML emails
  - JavaMailSender integration

- **Notification Types**
  - Order confirmation emails
  - Order status update emails
  - Seller verification emails
  - Password reset emails
  - Welcome emails

- **Notification Queuing**
  - Queue notifications for later processing
  - Redis-based queue
  - 24-hour retention

## Architecture

### Package Structure

```
com.catalog.notification/
├── controller/          # REST controllers
│   └── NotificationController.java
├── service/            # Business logic
│   ├── EmailService.java
│   └── NotificationService.java
├── config/             # Configuration
│   └── EmailConfig.java
├── dto/                # Data transfer objects
│   ├── EmailRequest.java
│   └── NotificationResponse.java
├── exception/          # Custom exceptions
│   └── NotificationException.java
└── resources/
    └── templates/      # Email templates
        ├── order-confirmation.html
        ├── order-status-update.html
        ├── seller-verification.html
        ├── password-reset.html
        └── welcome.html
```

## Configuration

### Application Properties

```properties
# Mail Configuration
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=${SMTP_USERNAME}
spring.mail.password=${SMTP_PASSWORD}
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# Redis Configuration (for queuing)
spring.data.redis.host=${REDIS_HOST:localhost}
spring.data.redis.port=${REDIS_PORT:6379}
```

### Environment Variables

| Variable | Description | Example |
|----------|-------------|---------|
| SMTP_USERNAME | SMTP username | your-email@gmail.com |
| SMTP_PASSWORD | SMTP password (app password) | app-specific-password |
| REDIS_HOST | Redis host | localhost |
| REDIS_PORT | Redis port | 6379 |

## API Endpoints

### Notification Endpoints

| Method | Endpoint | Description | Authorization |
|--------|----------|-------------|----------------|
| POST | `/api/v1/notification/send` | Send a notification | ADMIN |
| POST | `/api/v1/notification/queue` | Queue a notification | ADMIN |
| POST | `/api/v1/notification/order-confirmation` | Send order confirmation | SELLER, ADMIN |
| POST | `/api/v1/notification/order-status` | Send order status update | SELLER, ADMIN |
| POST | `/api/v1/notification/seller-verification` | Send seller verification | ADMIN |
| POST | `/api/v1/notification/password-reset` | Send password reset | Public |
| POST | `/api/v1/notification/welcome` | Send welcome email | Public |

## DTOs

### EmailRequest

```java
public record EmailRequest(
    String to,
    String subject,
    String templateName,
    Map<String, Object> templateVariables
) {}
```

### NotificationResponse

```java
public record NotificationResponse(
    String notificationId,
    String recipient,
    String subject,
    String status,
    Instant sentAt,
    String errorMessage
) {}
```

## Email Templates

### Order Confirmation
- Template: `order-confirmation.html`
- Variables: `orderNumber`, `customerName`, `year`

### Order Status Update
- Template: `order-status-update.html`
- Variables: `orderNumber`, `status`, `customerName`, `year`

### Seller Verification
- Template: `seller-verification.html`
- Variables: `sellerName`, `verificationLink`, `year`

### Password Reset
- Template: `password-reset.html`
- Variables: `userName`, `resetLink`, `year`

### Welcome Email
- Template: `welcome.html`
- Variables: `userName`, `year`

## Dependencies

### Module Dependencies

- `common` - Base exceptions

### External Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Mail
- Spring Boot Starter Data Redis
- Thymeleaf
- Lombok
- SpringDoc OpenAPI

## Email Providers

### Gmail (Development)
```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=app-specific-password
```

### SendGrid (Production)
```properties
spring.mail.host=smtp.sendgrid.net
spring.mail.port=587
spring.mail.username=apikey
spring.mail.password=SG.xxxxx
```

### AWS SES (Production)
```properties
spring.mail.host=email-smtp.us-east-1.amazonaws.com
spring.mail.port=587
spring.mail.username=AKIAIOSFODNN7EXAMPLE
spring.mail.password=xxxxxxxxxxxxxxxx
```

## Best Practices

1. **Rate Limiting**: Implement rate limiting to prevent spam
2. **Template Caching**: Cache compiled templates for performance
3. **Async Processing**: Use async methods for email sending
4. **Error Handling**: Log failed emails for retry
5. **Bounce Handling**: Handle bounce emails and unsubscribe requests
6. **SPF/DKIM**: Configure SPF and DKIM for better deliverability

## Future Enhancements

1. **Advanced Features**
   - Email scheduling
   - A/B testing
   - Email analytics (open rates, click rates)
   - Custom email templates per store

2. **Multi-channel**
   - SMS notifications (Twilio)
   - Push notifications
   - In-app notifications
   - Webhook notifications

3. **Marketing**
   - Campaign management
   - Segmentation
   - Automation workflows
   - Newsletter management

4. **Compliance**
   - GDPR compliance
   - CAN-SPAM compliance
   - Unsubscribe management
   - Consent tracking

## Troubleshooting

### Common Issues

1. **Email not sending**
   - Check SMTP credentials
   - Verify SMTP server is accessible
   - Check firewall rules
   - Review email logs

2. **Template not found**
   - Verify template file exists in resources/templates
   - Check template name spelling
   - Ensure Thymeleaf is configured

3. **Redis connection failed**
   - Verify Redis is running
   - Check Redis host and port
   - Ensure network connectivity

### Testing

Use mailhog for local email testing:
```yaml
# docker-compose.yml
mailhog:
  image: mailhog/mailhog
  ports:
    - "1025:1025"
    - "8025:8025"
```

Configure Spring Mail to use Mailhog:
```properties
spring.mail.host=mailhog
spring.mail.port=1025
```
