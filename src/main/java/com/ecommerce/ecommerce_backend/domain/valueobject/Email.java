package com.ecommerce.ecommerce_backend.domain.valueobject;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * كائن قيمة للبريد الإلكتروني
 * Email Value Object
 * 
 * يضمن صحة تنسيق البريد الإلكتروني
 * Ensures valid email format
 * 
 * Immutable - غير قابل للتغيير
 */
public final class Email {
    
    // =====================
    // Pattern للتحقق من البريد
    // Email validation pattern
    // =====================
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    
    private final String value;  // قيمة البريد - Email value
    
    // =====================
    // Constructor خاص - Private Constructor
    // =====================
    private Email(String value) {
        this.value = value;
        validate();
    }
    
    // =====================
    // Factory Method
    // =====================
    
    /**
     * إنشاء كائن بريد إلكتروني
     * Create Email object
     */
    public static Email of(String email) {
        // ✅ التحقق من null أو فارغ
        // Null or empty check
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        
        // ✅ تحويل لأحرف صغيرة وإزالة المسافات
        // Convert to lowercase and trim
        String normalized = email.trim().toLowerCase();
        
        return new Email(normalized);
    }
    
    // =====================
    // Domain Validation
    // =====================
    private void validate() {
        // ✅ التحقق من التنسيق
        // Validate format
        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid email format: " + value);
        }
        
        // ✅ التحقق من الطول
        // Validate length
        if (value.length() > 255) {
            throw new IllegalArgumentException("Email is too long (max 255 characters)");
        }
    }
    
    // =====================
    // Domain Behavior
    // =====================
    
    /**
     * الحصول على اسم المستخدم (قبل @)
     * Get username (before @)
     */
    public String getLocalPart() {
        return value.substring(0, value.indexOf('@'));
    }
    
    /**
     * الحصول على النطاق (بعد @)
     * Get domain (after @)
     */
    public String getDomain() {
        return value.substring(value.indexOf('@') + 1);
    }
    
    /**
     * هل البريد من نطاق معين
     * Is email from specific domain
     */
    public boolean isFromDomain(String domain) {
        return getDomain().equalsIgnoreCase(domain);
    }
    
    // =====================
    // Getters
    // =====================
    public String getValue() {
        return value;
    }
    
    // =====================
    // Object Methods
    // =====================
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Email email = (Email) o;
        return value.equals(email.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return value;
    }
}