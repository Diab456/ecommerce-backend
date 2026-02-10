package com.ecommerce.ecommerce_backend.domain.model.payment;

/**
 * طرق الدفع المتاحة
 * Available payment methods
 */
public enum PaymentMethod {
    CREDIT_CARD,    // بطاقة ائتمان - Credit Card
    DEBIT_CARD,     // بطاقة خصم - Debit Card
    PAYPAL,         // باي بال - PayPal
    STRIPE,         // سترايب - Stripe
    CASH_ON_DELIVERY // الدفع عند الاستلام - Cash on Delivery
}