package com.ecommerce.ecommerce_backend.api.payment;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommerce_backend.application.dto.response.common.ApiResponse;
import com.ecommerce.ecommerce_backend.application.port.in.PaymentServicePort;
import com.ecommerce.ecommerce_backend.domain.model.payment.Payment;
import com.ecommerce.ecommerce_backend.domain.model.payment.PaymentMethod;
import com.ecommerce.ecommerce_backend.infrastructure.config.security.CustomUserDetails;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    
    private final PaymentServicePort paymentService;
    
    public PaymentController(PaymentServicePort paymentService) {
        this.paymentService = paymentService;
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<PaymentResponse>> processPayment(
            @RequestBody PaymentRequest request,
            Authentication authentication) {
        UUID userId = extractUserId(authentication);
        
        Payment payment = paymentService.processPayment(
            request.getOrderId(),
            userId,
            request.getAmount(),
            PaymentMethod.valueOf(request.getPaymentMethod())
        );
        
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success("Payment processed successfully", toPaymentResponse(payment)));
    }
    
    @PostMapping("/{paymentId}/verify")
    public ResponseEntity<ApiResponse<PaymentResponse>> verifyPayment(
            @PathVariable UUID paymentId,
            @RequestParam String transactionId) {
        Payment payment = paymentService.verifyPayment(paymentId, transactionId);
        
        return ResponseEntity.ok(ApiResponse.success("Payment verified successfully", toPaymentResponse(payment)));
    }
    
    @PostMapping("/{paymentId}/refund")
    public ResponseEntity<ApiResponse<PaymentResponse>> refundPayment(
            @PathVariable UUID paymentId,
            @RequestParam String reason) {
        Payment payment = paymentService.refundPayment(paymentId, reason);
        
        return ResponseEntity.ok(ApiResponse.success("Payment refunded successfully", toPaymentResponse(payment)));
    }
    
    @GetMapping("/{paymentId}")
    public ResponseEntity<ApiResponse<PaymentResponse>> getPayment(@PathVariable UUID paymentId) {
        Payment payment = paymentService.getPaymentById(paymentId);
        return ResponseEntity.ok(ApiResponse.success("Payment retrieved successfully", toPaymentResponse(payment)));
    }
    
    @GetMapping("/order/{orderId}")
    public ResponseEntity<ApiResponse<PaymentResponse>> getPaymentByOrder(@PathVariable UUID orderId) {
        Payment payment = paymentService.getPaymentByOrderId(orderId);
        return ResponseEntity.ok(ApiResponse.success("Payment retrieved successfully", toPaymentResponse(payment)));
    }
    
    private UUID extractUserId(Authentication authentication) {
        Object principal = authentication.getPrincipal();
        
        if (principal instanceof CustomUserDetails) {
            return ((CustomUserDetails) principal).getUserId();
        }
        
        if (principal instanceof String) {
            return UUID.fromString((String) principal);
        }
        
        return UUID.fromString(authentication.getName());
    }
    
    private PaymentResponse toPaymentResponse(Payment payment) {
        return new PaymentResponse(
            payment.getId(),
            payment.getPaymentNumber(),
            payment.getOrderId(),
            payment.getUserId(),
            payment.getAmount(),
            payment.getPaymentMethod().name(),
            payment.getStatus().name(),
            payment.getExternalTransactionId(),
            payment.getReceiptUrl(),
            payment.getCreatedAt(),
            payment.getCompletedAt()
        );
    }
    
    public static class PaymentRequest {
        private UUID orderId;
        private BigDecimal amount;
        private String paymentMethod;
        
        public PaymentRequest() {}
        
        public UUID getOrderId() {
            return orderId;
        }
        
        public void setOrderId(UUID orderId) {
            this.orderId = orderId;
        }
        
        public BigDecimal getAmount() {
            return amount;
        }
        
        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }
        
        public String getPaymentMethod() {
            return paymentMethod;
        }
        
        public void setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
        }
    }
    
    public static class PaymentResponse {
        private UUID id;
        private String paymentNumber;
        private UUID orderId;
        private UUID userId;
        private BigDecimal amount;
        private String paymentMethod;
        private String status;
        private String externalTransactionId;
        private String receiptUrl;
        private java.time.LocalDateTime createdAt;
        private java.time.LocalDateTime completedAt;
        
        public PaymentResponse() {}
        
        public PaymentResponse(UUID id, String paymentNumber, UUID orderId, UUID userId,
                             BigDecimal amount, String paymentMethod, String status,
                             String externalTransactionId, String receiptUrl,
                             java.time.LocalDateTime createdAt, java.time.LocalDateTime completedAt) {
            this.id = id;
            this.paymentNumber = paymentNumber;
            this.orderId = orderId;
            this.userId = userId;
            this.amount = amount;
            this.paymentMethod = paymentMethod;
            this.status = status;
            this.externalTransactionId = externalTransactionId;
            this.receiptUrl = receiptUrl;
            this.createdAt = createdAt;
            this.completedAt = completedAt;
        }
        
        public UUID getId() { return id; }
        public void setId(UUID id) { this.id = id; }
        
        public String getPaymentNumber() { return paymentNumber; }
        public void setPaymentNumber(String paymentNumber) { this.paymentNumber = paymentNumber; }
        
        public UUID getOrderId() { return orderId; }
        public void setOrderId(UUID orderId) { this.orderId = orderId; }
        
        public UUID getUserId() { return userId; }
        public void setUserId(UUID userId) { this.userId = userId; }
        
        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }
        
        public String getPaymentMethod() { return paymentMethod; }
        public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
        
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        
        public String getExternalTransactionId() { return externalTransactionId; }
        public void setExternalTransactionId(String externalTransactionId) { this.externalTransactionId = externalTransactionId; }
        
        public String getReceiptUrl() { return receiptUrl; }
        public void setReceiptUrl(String receiptUrl) { this.receiptUrl = receiptUrl; }
        
        public java.time.LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(java.time.LocalDateTime createdAt) { this.createdAt = createdAt; }
        
        public java.time.LocalDateTime getCompletedAt() { return completedAt; }
        public void setCompletedAt(java.time.LocalDateTime completedAt) { this.completedAt = completedAt; }
    }
}