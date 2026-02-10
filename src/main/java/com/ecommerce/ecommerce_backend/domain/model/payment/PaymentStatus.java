package com.ecommerce.ecommerce_backend.domain.model.payment;

/**
 * حالات الدفع المختلفة
 * Payment statuses
 */
public enum PaymentStatus {
    PENDING,        // قيد الانتظار - Waiting for payment
    PROCESSING,     // جاري المعالجة - Payment is being processed
    COMPLETED,      // مكتمل - Payment successful
    FAILED,         // فشل - Payment failed
    CANCELLED,      // ملغي - Payment cancelled by user
    REFUNDED,       // مسترجع - Payment refunded
    EXPIRED         // منتهي - Payment session expired
}