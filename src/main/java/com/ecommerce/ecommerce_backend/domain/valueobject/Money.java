package com.ecommerce.ecommerce_backend.domain.valueobject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

/**
 * كائن قيمة للنقود
 * Money Value Object
 * 
 * يمثل قيمة نقدية مع العملة
 * Represents a monetary value with currency
 * 
 * Immutable - غير قابل للتغيير
 */
public final class Money {
    
    // =====================
    // الخصائص - Properties
    // =====================
    private final BigDecimal amount;     // المبلغ - Amount
    private final Currency currency;     // العملة - Currency (USD, EUR, EGP)
    
    // =====================
    // العملات الشائعة - Common Currencies
    // =====================
    public static final Currency USD = Currency.getInstance("USD");
    public static final Currency EUR = Currency.getInstance("EUR");
    public static final Currency EGP = Currency.getInstance("EGP");
    
    // =====================
    // Constructor خاص - Private Constructor
    // =====================
    private Money(BigDecimal amount, Currency currency) {
        this.amount = amount;
        this.currency = currency;
        validate();
    }
    
    // =====================
    // Factory Methods
    // =====================
    
    /**
     * إنشاء كائن نقود
     * Create Money object
     */
    public static Money of(BigDecimal amount, Currency currency) {
        // ✅ التحقق من null
        // Null check
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (currency == null) {
            throw new IllegalArgumentException("Currency cannot be null");
        }
        
        // ✅ تقريب المبلغ لرقمين عشريين
        // Round amount to 2 decimal places
        BigDecimal roundedAmount = amount.setScale(2, RoundingMode.HALF_UP);
        
        return new Money(roundedAmount, currency);
    }
    
    /**
     * إنشاء نقود بالدولار
     * Create Money in USD
     */
    public static Money ofUSD(BigDecimal amount) {
        return Money.of(amount, USD);
    }
    
    /**
     * إنشاء نقود بالجنيه المصري
     * Create Money in EGP
     */
    public static Money ofEGP(BigDecimal amount) {
        return Money.of(amount, EGP);
    }
    
    /**
     * إنشاء نقود باليورو
     * Create Money in EUR
     */
    public static Money ofEUR(BigDecimal amount) {
        return Money.of(amount, EUR);
    }
    
    /**
     * إنشاء صفر من عملة معينة
     * Create zero for a currency
     */
    public static Money zero(Currency currency) {
        return Money.of(BigDecimal.ZERO, currency);
    }
    
    // =====================
    // Domain Validation
    // =====================
    private void validate() {
        // التحقق من أن المبلغ ليس سالب
        // Validate amount is not negative
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
    }
    
    // =====================
    // Domain Behavior - العمليات الحسابية
    // =====================
    
    /**
     * جمع مبلغين
     * Add two amounts
     */
    public Money add(Money other) {
        // ✅ التحقق من نفس العملة
        // Check same currency
        assertSameCurrency(other);
        
        BigDecimal newAmount = this.amount.add(other.amount);
        return Money.of(newAmount, this.currency);
    }
    
    /**
     * طرح مبلغين
     * Subtract two amounts
     */
    public Money subtract(Money other) {
        // ✅ التحقق من نفس العملة
        // Check same currency
        assertSameCurrency(other);
        
        BigDecimal newAmount = this.amount.subtract(other.amount);
        
        // ✅ التحقق من عدم السالبية
        // Check not negative
        if (newAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Result cannot be negative");
        }
        
        return Money.of(newAmount, this.currency);
    }
    
    /**
     * ضرب في عدد
     * Multiply by quantity
     */
    public Money multiply(int multiplier) {
        if (multiplier < 0) {
            throw new IllegalArgumentException("Multiplier cannot be negative");
        }
        
        BigDecimal newAmount = this.amount.multiply(BigDecimal.valueOf(multiplier));
        return Money.of(newAmount, this.currency);
    }
    
    /**
     * ضرب في نسبة مئوية
     * Multiply by percentage
     */
    public Money multiplyByPercentage(BigDecimal percentage) {
        if (percentage.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Percentage cannot be negative");
        }
        
        BigDecimal factor = percentage.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);
        BigDecimal newAmount = this.amount.multiply(factor);
        return Money.of(newAmount, this.currency);
    }
    
    /**
     * قسمة على عدد
     * Divide by number
     */
    public Money divide(int divisor) {
        if (divisor <= 0) {
            throw new IllegalArgumentException("Divisor must be positive");
        }
        
        BigDecimal newAmount = this.amount.divide(
            BigDecimal.valueOf(divisor), 
            2, 
            RoundingMode.HALF_UP
        );
        return Money.of(newAmount, this.currency);
    }
    
    // =====================
    // Comparison Methods - طرق المقارنة
    // =====================
    
    /**
     * هل أكبر من
     * Is greater than
     */
    public boolean isGreaterThan(Money other) {
        assertSameCurrency(other);
        return this.amount.compareTo(other.amount) > 0;
    }
    
    /**
     * هل أكبر من أو يساوي
     * Is greater than or equal
     */
    public boolean isGreaterThanOrEqual(Money other) {
        assertSameCurrency(other);
        return this.amount.compareTo(other.amount) >= 0;
    }
    
    /**
     * هل أصغر من
     * Is less than
     */
    public boolean isLessThan(Money other) {
        assertSameCurrency(other);
        return this.amount.compareTo(other.amount) < 0;
    }
    
    /**
     * هل يساوي صفر
     * Is zero
     */
    public boolean isZero() {
        return this.amount.compareTo(BigDecimal.ZERO) == 0;
    }
    
    /**
     * هل موجب
     * Is positive
     */
    public boolean isPositive() {
        return this.amount.compareTo(BigDecimal.ZERO) > 0;
    }
    
    // =====================
    // Helper Methods
    // =====================
    
    /**
     * التحقق من نفس العملة
     * Assert same currency
     */
    private void assertSameCurrency(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException(
                String.format("Cannot operate on different currencies: %s and %s",
                    this.currency.getCurrencyCode(),
                    other.currency.getCurrencyCode())
            );
        }
    }
    
    // =====================
    // Getters
    // =====================
    public BigDecimal getAmount() {
        return amount;
    }
    
    public Currency getCurrency() {
        return currency;
    }
    
    public String getCurrencyCode() {
        return currency.getCurrencyCode();
    }
    
    // =====================
    // Object Methods
    // =====================
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return amount.compareTo(money.amount) == 0 && 
               currency.equals(money.currency);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }
    
    @Override
    public String toString() {
        return String.format("%s %s", currency.getSymbol(), amount);
    }
}