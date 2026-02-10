package com.ecommerce.ecommerce_backend.domain.model.payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * نموذج الدفع - كيان رئيسي
 * Payment Domain Model - Aggregate Root
 * 
 * يدير جميع عمليات الدفع والتحقق منها
 * Manages all payment operations and validations
 */
public class Payment {
    
    // =====================
    // الخصائص الأساسية - Core Properties
    // =====================
    private UUID id;                        // معرف فريد - Unique identifier
    private String paymentNumber;           // رقم الدفع - Payment reference number
    private UUID orderId;                   // معرف الطلب - Order ID
    private UUID userId;                    // معرف المستخدم - User ID
    private BigDecimal amount;              // المبلغ - Payment amount
    private PaymentMethod paymentMethod;    // طريقة الدفع - Payment method
    private PaymentStatus status;           // حالة الدفع - Payment status
    
    // =====================
    // معلومات البوابة الخارجية - External Gateway Info
    // =====================
    private String externalTransactionId;   // معرف المعاملة الخارجي (Stripe/PayPal)
    private String paymentGateway;          // اسم البوابة - Gateway name (Stripe, PayPal)
    
    // =====================
    // بيانات إضافية - Additional Data
    // =====================
    private String paymentDetails;          // تفاصيل إضافية (آخر 4 أرقام من البطاقة)
    private String failureReason;           // سبب الفشل - Failure reason
    private String receiptUrl;              // رابط الإيصال - Receipt URL
    
    // =====================
    // التواريخ - Timestamps
    // =====================
    private LocalDateTime createdAt;        // تاريخ الإنشاء - Created at
    private LocalDateTime processedAt;      // تاريخ المعالجة - Processed at
    private LocalDateTime completedAt;      // تاريخ الاكتمال - Completed at
    private LocalDateTime refundedAt;       // تاريخ الاسترجاع - Refunded at
    private LocalDateTime expiresAt;        // تاريخ انتهاء الصلاحية - Expires at

    // =====================
    // Constructor خاص - Private Constructor
    // =====================
    private Payment() {}

    // =====================
    // Builder Pattern
    // =====================
    public static class Builder {
        private UUID id;
        private String paymentNumber;
        private UUID orderId;
        private UUID userId;
        private BigDecimal amount;
        private PaymentMethod paymentMethod;
        private PaymentStatus status;
        private String externalTransactionId;
        private String paymentGateway;
        private String paymentDetails;
        private String failureReason;
        private String receiptUrl;
        private LocalDateTime createdAt;
        private LocalDateTime processedAt;
        private LocalDateTime completedAt;
        private LocalDateTime refundedAt;
        private LocalDateTime expiresAt;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder paymentNumber(String paymentNumber) {
            this.paymentNumber = paymentNumber;
            return this;
        }

        public Builder orderId(UUID orderId) {
            this.orderId = orderId;
            return this;
        }

        public Builder userId(UUID userId) {
            this.userId = userId;
            return this;
        }

        public Builder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public Builder paymentMethod(PaymentMethod paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        public Builder status(PaymentStatus status) {
            this.status = status;
            return this;
        }

        public Builder externalTransactionId(String externalTransactionId) {
            this.externalTransactionId = externalTransactionId;
            return this;
        }

        public Builder paymentGateway(String paymentGateway) {
            this.paymentGateway = paymentGateway;
            return this;
        }

        public Builder paymentDetails(String paymentDetails) {
            this.paymentDetails = paymentDetails;
            return this;
        }

        public Builder failureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }

        public Builder receiptUrl(String receiptUrl) {
            this.receiptUrl = receiptUrl;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder processedAt(LocalDateTime processedAt) {
            this.processedAt = processedAt;
            return this;
        }

        public Builder completedAt(LocalDateTime completedAt) {
            this.completedAt = completedAt;
            return this;
        }

        public Builder refundedAt(LocalDateTime refundedAt) {
            this.refundedAt = refundedAt;
            return this;
        }

        public Builder expiresAt(LocalDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * بناء كائن Payment
         * Build Payment object
         */
        public Payment build() {
            Payment payment = new Payment();
            
            // ✅ تجنب Ternary Trap باستخدام Objects
            // Avoid Ternary Trap using Objects utility
            payment.id = Objects.requireNonNullElseGet(this.id, UUID::randomUUID);
            
            // ✅ توليد رقم دفع تلقائي إذا لم يتم تحديده
            // Generate payment number automatically if not provided
            if (this.paymentNumber == null) {
                payment.paymentNumber = "PAY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            } else {
                payment.paymentNumber = this.paymentNumber;
            }
            
            payment.orderId = this.orderId;
            payment.userId = this.userId;
            payment.amount = this.amount;
            payment.paymentMethod = this.paymentMethod;
            
            // ✅ الحالة الافتراضية PENDING
            // Default status is PENDING
            payment.status = Objects.requireNonNullElse(this.status, PaymentStatus.PENDING);
            
            payment.externalTransactionId = this.externalTransactionId;
            payment.paymentGateway = this.paymentGateway;
            payment.paymentDetails = this.paymentDetails;
            payment.failureReason = this.failureReason;
            payment.receiptUrl = this.receiptUrl;
            
            // ✅ تعيين التواريخ الافتراضية
            // Set default timestamps
            payment.createdAt = Objects.requireNonNullElseGet(this.createdAt, LocalDateTime::now);
            payment.processedAt = this.processedAt;
            payment.completedAt = this.completedAt;
            payment.refundedAt = this.refundedAt;
            
            // ✅ تعيين تاريخ انتهاء الصلاحية (15 دقيقة)
            // Set expiration time (15 minutes from now)
            if (this.expiresAt == null) {
                payment.expiresAt = LocalDateTime.now().plusMinutes(15);
            } else {
                payment.expiresAt = this.expiresAt;
            }
            
            // ✅ التحقق من صحة البيانات
            // Validate payment data
            payment.validate();
            
            return payment;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    // =====================
    // التحقق من صحة البيانات - Domain Validation
    // =====================
    private void validate() {
        // التحقق من معرف الطلب - Validate order ID
        if (orderId == null) {
            throw new IllegalArgumentException("Order ID cannot be null");
        }
        
        // التحقق من معرف المستخدم - Validate user ID
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        
        // التحقق من المبلغ - Validate amount
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
        
        // التحقق من طريقة الدفع - Validate payment method
        if (paymentMethod == null) {
            throw new IllegalArgumentException("Payment method cannot be null");
        }
    }

    // =====================
    // سلوكيات النطاق - Domain Behavior Methods
    // =====================
    
    /**
     * بدء معالجة الدفع
     * Start processing payment
     */
    public void process() {
        // التحقق من الحالة الحالية - Check current status
        if (this.status != PaymentStatus.PENDING) {
            throw new IllegalStateException("Only pending payments can be processed");
        }
        
        // التحقق من عدم انتهاء الصلاحية - Check not expired
        if (isExpired()) {
            throw new IllegalStateException("Payment session has expired");
        }
        
        // تحديث الحالة والتاريخ - Update status and timestamp
        this.status = PaymentStatus.PROCESSING;
        this.processedAt = LocalDateTime.now();
    }

    /**
     * إكمال الدفع بنجاح
     * Complete payment successfully
     */
    public void complete(String transactionId, String receiptUrl) {
        // التحقق من الحالة - Validate status
        if (this.status != PaymentStatus.PROCESSING) {
            throw new IllegalStateException("Only processing payments can be completed");
        }
        
        // التحقق من معرف المعاملة - Validate transaction ID
        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalArgumentException("Transaction ID cannot be empty");
        }
        
        // تحديث البيانات - Update data
        this.status = PaymentStatus.COMPLETED;
        this.externalTransactionId = transactionId;
        this.receiptUrl = receiptUrl;
        this.completedAt = LocalDateTime.now();
    }

    /**
     * فشل الدفع
     * Fail payment
     */
    public void fail(String reason) {
        // التحقق من الحالة - Validate status
        if (this.status == PaymentStatus.COMPLETED) {
            throw new IllegalStateException("Completed payments cannot be failed");
        }
        if (this.status == PaymentStatus.REFUNDED) {
            throw new IllegalStateException("Refunded payments cannot be failed");
        }
        
        // تحديث الحالة وسبب الفشل - Update status and failure reason
        this.status = PaymentStatus.FAILED;
        this.failureReason = reason;
    }

    /**
     * إلغاء الدفع
     * Cancel payment
     */
    public void cancel() {
        // التحقق من إمكانية الإلغاء - Check if cancellable
        if (this.status == PaymentStatus.COMPLETED) {
            throw new IllegalStateException("Completed payments cannot be cancelled. Use refund instead.");
        }
        if (this.status == PaymentStatus.REFUNDED) {
            throw new IllegalStateException("Refunded payments cannot be cancelled");
        }
        
        // تحديث الحالة - Update status
        this.status = PaymentStatus.CANCELLED;
    }

    /**
     * استرجاع المبلغ
     * Refund payment
     */
    public void refund(String reason) {
        // التحقق من الحالة - Validate status
        if (this.status != PaymentStatus.COMPLETED) {
            throw new IllegalStateException("Only completed payments can be refunded");
        }
        
        // تحديث الحالة والتاريخ - Update status and timestamp
        this.status = PaymentStatus.REFUNDED;
        this.failureReason = reason; // استخدام failureReason لسبب الاسترجاع
        this.refundedAt = LocalDateTime.now();
    }

    /**
     * انتهاء صلاحية الدفع
     * Expire payment
     */
    public void expire() {
        // التحقق من الحالة - Validate status
        if (this.status == PaymentStatus.COMPLETED) {
            throw new IllegalStateException("Completed payments cannot expire");
        }
        if (this.status == PaymentStatus.REFUNDED) {
            throw new IllegalStateException("Refunded payments cannot expire");
        }
        
        // تحديث الحالة - Update status
        this.status = PaymentStatus.EXPIRED;
    }

    /**
     * التحقق من انتهاء الصلاحية
     * Check if payment is expired
     */
    public boolean isExpired() {
        return LocalDateTime.now().isAfter(this.expiresAt);
    }

    /**
     * التحقق من اكتمال الدفع
     * Check if payment is completed
     */
    public boolean isCompleted() {
        return this.status == PaymentStatus.COMPLETED;
    }

    /**
     * التحقق من إمكانية الاسترجاع
     * Check if payment can be refunded
     */
    public boolean canBeRefunded() {
        return this.status == PaymentStatus.COMPLETED;
    }

    /**
     * التحقق من فشل الدفع
     * Check if payment failed
     */
    public boolean isFailed() {
        return this.status == PaymentStatus.FAILED;
    }

    /**
     * الحصول على الوقت المتبقي حتى انتهاء الصلاحية (بالدقائق)
     * Get remaining time until expiration (in minutes)
     */
    public long getRemainingMinutes() {
        if (isExpired()) {
            return 0;
        }
        LocalDateTime now = LocalDateTime.now();
        return java.time.Duration.between(now, this.expiresAt).toMinutes();
    }

    // =====================
    // Getters
    // =====================
    public UUID getId() {
        return id;
    }

    public String getPaymentNumber() {
        return paymentNumber;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public UUID getUserId() {
        return userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public String getExternalTransactionId() {
        return externalTransactionId;
    }

    public String getPaymentGateway() {
        return paymentGateway;
    }

    public String getPaymentDetails() {
        return paymentDetails;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public String getReceiptUrl() {
        return receiptUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getProcessedAt() {
        return processedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public LocalDateTime getRefundedAt() {
        return refundedAt;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    // =====================
    // Object Methods
    // =====================
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Payment payment = (Payment) o;
        return Objects.equals(id, payment.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentNumber='" + paymentNumber + '\'' +
                ", amount=" + amount +
                ", method=" + paymentMethod +
                ", status=" + status +
                '}';
    }
}