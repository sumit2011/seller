package com.catalog.notification.service;

import com.catalog.notification.dto.EmailRequest;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.Map;

/**
 * Service for sending emails
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    /**
     * Send email using template
     */
    public void sendEmail(EmailRequest request) {
        log.info("Sending email to: {} with template: {}", request.to(), request.templateName());

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(request.to());
            helper.setSubject(request.subject());
            helper.setFrom("noreply@productcatalog.com");

            // Process template
            Context context = new Context();
            if (request.templateVariables() != null) {
                request.templateVariables().forEach(context::setVariable);
            }

            String htmlContent = templateEngine.process(request.templateName(), context);
            helper.setText(htmlContent, true);

            mailSender.send(message);
            log.info("Email sent successfully to: {}", request.to());

        } catch (Exception e) {
            log.error("Failed to send email to: {}", request.to(), e);
            throw new com.catalog.notification.exception.NotificationException("Failed to send email: " + e.getMessage());
        }
    }

    /**
     * Send simple text email
     */
    public void sendSimpleEmail(String to, String subject, String content) {
        log.info("Sending simple email to: {}", to);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setFrom("noreply@productcatalog.com");
            helper.setText(content, false);

            mailSender.send(message);
            log.info("Simple email sent successfully to: {}", to);

        } catch (Exception e) {
            log.error("Failed to send simple email to: {}", to, e);
            throw new com.catalog.notification.exception.NotificationException("Failed to send email: " + e.getMessage());
        }
    }
}
