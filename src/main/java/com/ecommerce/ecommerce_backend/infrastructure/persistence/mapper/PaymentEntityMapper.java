package com.ecommerce.ecommerce_backend.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.domain.model.payment.Payment;
import com.ecommerce.ecommerce_backend.domain.model.payment.PaymentMethod;
import com.ecommerce.ecommerce_backend.domain.model.payment.PaymentStatus;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.PaymentEntity;

@Component
public class PaymentEntityMapper {
    
    public PaymentEntity toEntity(Payment payment) {
        if (payment == null) {
            return null;
        }
        
        PaymentEntity entity = new PaymentEntity();
        entity.setId(payment.getId());
        entity.setPaymentNumber(payment.getPaymentNumber());
        entity.setOrderId(payment.getOrderId());
        entity.setUserId(payment.getUserId());
        entity.setAmount(payment.getAmount());
        entity.setPaymentMethod(payment.getPaymentMethod().name());
        entity.setStatus(payment.getStatus().name());
        entity.setExternalTransactionId(payment.getExternalTransactionId());
        entity.setPaymentGateway(payment.getPaymentGateway());
        entity.setPaymentDetails(payment.getPaymentDetails());
        entity.setFailureReason(payment.getFailureReason());
        entity.setReceiptUrl(payment.getReceiptUrl());
        entity.setCreatedAt(payment.getCreatedAt());
        entity.setProcessedAt(payment.getProcessedAt());
        entity.setCompletedAt(payment.getCompletedAt());
        entity.setRefundedAt(payment.getRefundedAt());
        entity.setExpiresAt(payment.getExpiresAt());
        
        return entity;
    }
    
    public Payment toDomain(PaymentEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return Payment.builder()
            .id(entity.getId())
            .paymentNumber(entity.getPaymentNumber())
            .orderId(entity.getOrderId())
            .userId(entity.getUserId())
            .amount(entity.getAmount())
            .paymentMethod(PaymentMethod.valueOf(entity.getPaymentMethod()))
            .status(PaymentStatus.valueOf(entity.getStatus()))
            .externalTransactionId(entity.getExternalTransactionId())
            .paymentGateway(entity.getPaymentGateway())
            .paymentDetails(entity.getPaymentDetails())
            .failureReason(entity.getFailureReason())
            .receiptUrl(entity.getReceiptUrl())
            .createdAt(entity.getCreatedAt())
            .processedAt(entity.getProcessedAt())
            .completedAt(entity.getCompletedAt())
            .refundedAt(entity.getRefundedAt())
            .expiresAt(entity.getExpiresAt())
            .build();
    }
}