package com.ecommerce.ecommerce_backend.application.port.out;

import java.util.UUID;

public interface EmailServicePort {
    
    void sendRegistrationEmail(String email, String userName);
    
    void sendOrderConfirmationEmail(String email, UUID orderId, String orderNumber);
    
    void sendPaymentConfirmationEmail(String email, UUID paymentId, String transactionId);
    
    void sendPasswordResetEmail(String email, String resetToken);
    
    void sendOrderShippedEmail(String email, UUID orderId, String trackingNumber);
    
    void sendOrderDeliveredEmail(String email, UUID orderId);
}