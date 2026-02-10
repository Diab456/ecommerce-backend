package com.ecommerce.ecommerce_backend.infrastructure.adapter.email;

import java.util.UUID;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.application.port.out.EmailServicePort;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Component
public class EmailServiceAdapter implements EmailServicePort {
    
    private final JavaMailSender mailSender;
    
    public EmailServiceAdapter(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }
    
    @Override
    @Async
    public void sendRegistrationEmail(String email, String userName) {
        String subject = "Welcome to E-Commerce!";
        String body = String.format("Hello %s,\n\nThank you for registering with us!", userName);
        sendEmail(email, subject, body);
    }
    
    @Override
    @Async
    public void sendOrderConfirmationEmail(String email, UUID orderId, String orderNumber) {
        String subject = "Order Confirmation - " + orderNumber;
        String body = String.format("Your order %s has been confirmed.", orderNumber);
        sendEmail(email, subject, body);
    }
    
    @Override
    @Async
    public void sendPaymentConfirmationEmail(String email, UUID paymentId, String transactionId) {
        String subject = "Payment Confirmed";
        String body = String.format("Your payment %s has been processed successfully.", transactionId);
        sendEmail(email, subject, body);
    }
    
    @Override
    @Async
    public void sendPasswordResetEmail(String email, String resetToken) {
        String subject = "Password Reset Request";
        String body = String.format("Use this token to reset your password: %s", resetToken);
        sendEmail(email, subject, body);
    }
    
    @Override
    @Async
    public void sendOrderShippedEmail(String email, UUID orderId, String trackingNumber) {
        String subject = "Your Order Has Been Shipped";
        String body = String.format("Your order has been shipped. Tracking number: %s", trackingNumber);
        sendEmail(email, subject, body);
    }
    
    @Override
    @Async
    public void sendOrderDeliveredEmail(String email, UUID orderId) {
        String subject = "Order Delivered";
        String body = "Your order has been delivered successfully.";
        sendEmail(email, subject, body);
    }
    
    private void sendEmail(String to, String subject, String body) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, false);
            
            mailSender.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }
}