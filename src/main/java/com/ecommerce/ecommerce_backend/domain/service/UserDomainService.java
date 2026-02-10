package com.ecommerce.ecommerce_backend.domain.service;

import com.ecommerce.ecommerce_backend.domain.model.user.User;
import com.ecommerce.ecommerce_backend.domain.model.user.Role;
import com.ecommerce.ecommerce_backend.domain.valueobject.Email;

import java.util.Objects;
import java.util.Set;

/**
 * خدمة نطاق المستخدم
 * User Domain Service
 * 
 * تحتوي على منطق الأعمال الذي لا يناسب وضعه في User Entity
 * Contains business logic that doesn't fit in User Entity
 */
public class UserDomainService {
    
    // =====================
    // الثوابت - Constants
    // =====================
    
    // ✅ الحد الأدنى لطول كلمة المرور - Minimum password length
    private static final int MIN_PASSWORD_LENGTH = 8;
    
    // ✅ الأحرف الخاصة المسموحة - Allowed special characters
    private static final String SPECIAL_CHARACTERS = "!@#$%^&*()_+-=[]{}|;:,.<>?";
    
    // ✅ نطاقات البريد المحظورة - Blocked email domains
    private static final Set<String> BLOCKED_EMAIL_DOMAINS = Set.of(
        "tempmail.com",
        "throwaway.email",
        "guerrillamail.com",
        "10minutemail.com",
        "mailinator.com",
        "yopmail.com"
    );
    
    // =====================
    // User Management - إدارة المستخدمين
    // =====================
    
    /**
     * التحقق من إمكانية ترقية المستخدم إلى مشرف
     * Check if user can be promoted to admin
     * 
     * @param user المستخدم - The user
     * @return true إذا كان ممكن - if promotion is allowed
     */
    public boolean canBePromotedToAdmin(User user) {
        // ✅ التحقق من null
        // Null check
        Objects.requireNonNull(user, "User cannot be null");
        
        // ✅ المستخدم يجب أن يكون نشط
        // User must be active
        if (!user.isActive()) {
            return false;
        }
        
        // ✅ لا يمكن ترقية من هو مشرف بالفعل
        // Cannot promote if already admin
        return !user.hasRole(Role.ADMIN);
    }
    
    /**
     * التحقق من إمكانية حذف المستخدم
     * Check if user can be deleted
     * 
     * @param user المستخدم - The user
     * @return true إذا كان ممكن - if deletion is allowed
     */
    public boolean canBeDeleted(User user) {
        // ✅ التحقق من null
        // Null check
        Objects.requireNonNull(user, "User cannot be null");
        
        // ✅ لا يمكن حذف المشرفين
        // Cannot delete admins
        if (user.hasRole(Role.ADMIN)) {
            return false;
        }
        
        // ✅ يمكن حذف المستخدمين الموقوفين أو غير النشطين
        // Can delete suspended or inactive users
        return !user.isActive();
    }
    
    // =====================
    // Password Validation - التحقق من كلمة المرور
    // =====================
    
    /**
     * التحقق من تطابق كلمتي المرور
     * Validate password match
     * 
     * @param password كلمة المرور - Password
     * @param confirmPassword تأكيد كلمة المرور - Confirm password
     * @return true إذا تطابقت - if passwords match
     */
    public boolean passwordsMatch(String password, String confirmPassword) {
        // ✅ التحقق من null لكليهما
        // Null check for both
        if (password == null || confirmPassword == null) {
            return false;
        }
        
        return password.equals(confirmPassword);
    }
    
    /**
     * التحقق من قوة كلمة المرور
     * Validate password strength
     * 
     * @param password كلمة المرور - Password
     * @return true إذا كانت قوية - if password is strong
     */
    public boolean isPasswordStrong(String password) {
        // ✅ التحقق من null أو فارغ
        // Null or blank check
        if (password == null || password.isBlank()) {
            return false;
        }
        
        // ✅ التحقق من الطول
        // Check length
        if (password.length() < MIN_PASSWORD_LENGTH) {
            return false;
        }
        
        // ✅ التحقق من وجود حرف كبير
        // Must contain uppercase letter
        boolean hasUppercase = false;
        
        // ✅ التحقق من وجود حرف صغير
        // Must contain lowercase letter
        boolean hasLowercase = false;
        
        // ✅ التحقق من وجود رقم
        // Must contain digit
        boolean hasDigit = false;
        
        // ✅ التحقق من وجود رمز خاص
        // Must contain special character
        boolean hasSpecial = false;
        
        // ✅ فحص كل حرف مرة واحدة - Check each character once
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowercase = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (SPECIAL_CHARACTERS.indexOf(c) >= 0) {
                hasSpecial = true;
            }
            
            // ✅ توقف مبكراً إذا تحققت جميع الشروط
            // Early exit if all conditions met
            if (hasUppercase && hasLowercase && hasDigit && hasSpecial) {
                return true;
            }
        }
        
        return hasUppercase && hasLowercase && hasDigit && hasSpecial;
    }
    
    /**
     * الحصول على متطلبات كلمة المرور المفقودة
     * Get missing password requirements
     * 
     * @param password كلمة المرور - Password
     * @return رسالة الخطأ - Error message
     */
    public String getPasswordRequirements(String password) {
        if (password == null || password.isBlank()) {
            return "Password is required";
        }
        
        StringBuilder requirements = new StringBuilder();
        
        if (password.length() < MIN_PASSWORD_LENGTH) {
            requirements.append("Must be at least ").append(MIN_PASSWORD_LENGTH).append(" characters. ");
        }
        
        if (!password.chars().anyMatch(Character::isUpperCase)) {
            requirements.append("Must contain uppercase letter. ");
        }
        
        if (!password.chars().anyMatch(Character::isLowerCase)) {
            requirements.append("Must contain lowercase letter. ");
        }
        
        if (!password.chars().anyMatch(Character::isDigit)) {
            requirements.append("Must contain digit. ");
        }
        
        boolean hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (SPECIAL_CHARACTERS.indexOf(c) >= 0) {
                hasSpecial = true;
                break;
            }
        }
        
        if (!hasSpecial) {
            requirements.append("Must contain special character. ");
        }
        
        return requirements.toString().trim();
    }
    
    // =====================
    // Email Validation - التحقق من البريد الإلكتروني
    // =====================
    
    /**
     * التحقق من صلاحية البريد الإلكتروني للتسجيل
     * Validate email for registration
     * 
     * @param emailString البريد الإلكتروني - Email string
     * @return true إذا كان صالح - if email is valid
     */
    public boolean isEmailValidForRegistration(String emailString) {
        // ✅ التحقق من null أو فارغ
        // Null or blank check
        if (emailString == null || emailString.isBlank()) {
            return false;
        }
        
        try {
            // ✅ استخدام Value Object للتحقق من التنسيق
            // Use Value Object for format validation
            Email email = Email.of(emailString);
            
            // ✅ التحقق من النطاقات المحظورة
            // Check blocked domains
            String domain = email.getDomain();
            
            return !BLOCKED_EMAIL_DOMAINS.contains(domain.toLowerCase());
            
        } catch (IllegalArgumentException e) {
            // ✅ التنسيق غير صحيح - Invalid format
            return false;
        }
    }
    
    /**
     * التحقق من نطاق البريد الإلكتروني
     * Check if email domain is allowed
     * 
     * @param emailString البريد الإلكتروني - Email string
     * @param allowedDomains النطاقات المسموحة - Allowed domains
     * @return true إذا كان مسموح - if domain is allowed
     */
    public boolean isEmailFromAllowedDomain(String emailString, Set<String> allowedDomains) {
        // ✅ التحقق من المعاملات
        // Validate parameters
        if (emailString == null || allowedDomains == null || allowedDomains.isEmpty()) {
            return false;
        }
        
        try {
            Email email = Email.of(emailString);
            String domain = email.getDomain().toLowerCase();
            
            // ✅ البحث عن النطاق في القائمة المسموحة
            // Search for domain in allowed list
            for (String allowedDomain : allowedDomains) {
                if (domain.equals(allowedDomain.toLowerCase())) {
                    return true;
                }
            }
            
            return false;
            
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
    
    // =====================
    // Business Calculations - الحسابات التجارية
    // =====================
    
    /**
     * حساب نقاط ولاء المستخدم
     * Calculate user loyalty points
     * 
     * @param user المستخدم - User
     * @param totalSpent المبلغ المنفق - Total spent amount
     * @return نقاط الولاء - Loyalty points
     */
    public int calculateLoyaltyPoints(User user, double totalSpent) {
        // ✅ التحقق من null
        // Null check
        Objects.requireNonNull(user, "User cannot be null");
        
        // ✅ التحقق من المبلغ
        // Validate amount
        if (totalSpent < 0) {
            throw new IllegalArgumentException("Total spent cannot be negative");
        }
        
        // ✅ نقطة واحدة لكل دولار - One point per dollar
        int basePoints = (int) totalSpent;
        
        // ✅ مضاعفة للمشرفين - Double for admins
        if (user.hasRole(Role.ADMIN)) {
            // ✅ تجنب overflow
            // Avoid overflow
            if (basePoints > Integer.MAX_VALUE / 2) {
                return Integer.MAX_VALUE;
            }
            return basePoints * 2;
        }
        
        // ✅ مكافأة إضافية للمشرفين - Bonus for moderators
        if (user.hasRole(Role.MODERATOR)) {
            // ✅ مكافأة 50% - 50% bonus
            int bonus = basePoints / 2;
            
            // ✅ تجنب overflow
            // Avoid overflow
            if (basePoints > Integer.MAX_VALUE - bonus) {
                return Integer.MAX_VALUE;
            }
            
            return basePoints + bonus;
        }
        
        return basePoints;
    }
    
    /**
     * حساب مستوى المستخدم بناءً على النقاط
     * Calculate user level based on points
     * 
     * @param loyaltyPoints نقاط الولاء - Loyalty points
     * @return المستوى - User level
     */
    public String calculateUserLevel(int loyaltyPoints) {
        // ✅ التحقق من القيمة السالبة
        // Check negative value
        if (loyaltyPoints < 0) {
            throw new IllegalArgumentException("Loyalty points cannot be negative");
        }
        
        // ✅ تحديد المستوى - Determine level
        if (loyaltyPoints >= 10000) {
            return "Platinum";
        } else if (loyaltyPoints >= 5000) {
            return "Gold";
        } else if (loyaltyPoints >= 1000) {
            return "Silver";
        } else {
            return "Bronze";
        }
    }
    
    // =====================
    // Utility Methods - طرق مساعدة
    // =====================
    
    /**
     * التحقق من صلاحية اسم المستخدم
     * Validate username format
     * 
     * @param username اسم المستخدم - Username
     * @return true إذا كان صالح - if username is valid
     */
    public boolean isValidUsername(String username) {
        // ✅ التحقق من null أو فارغ
        // Null or blank check
        if (username == null || username.isBlank()) {
            return false;
        }
        
        // ✅ التحقق من الطول (3-20 حرف)
        // Check length (3-20 characters)
        int length = username.length();
        if (length < 3 || length > 20) {
            return false;
        }
        
        // ✅ يجب أن يبدأ بحرف
        // Must start with letter
        char firstChar = username.charAt(0);
        if (!Character.isLetter(firstChar)) {
            return false;
        }
        
        // ✅ يحتوي فقط على حروف وأرقام وشرطة سفلية
        // Contains only letters, digits, and underscore
        for (char c : username.toCharArray()) {
            if (!Character.isLetterOrDigit(c) && c != '_') {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * توليد اسم مستخدم مقترح
     * Generate suggested username
     * 
     * @param firstName الاسم الأول - First name
     * @param lastName الاسم الأخير - Last name
     * @return اسم مستخدم مقترح - Suggested username
     */
    public String generateSuggestedUsername(String firstName, String lastName) {
        // ✅ التحقق من المدخلات
        // Validate inputs
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name is required");
        }
        
        // ✅ إنشاء اسم مستخدم أساسي
        // Create base username
        StringBuilder username = new StringBuilder();
        username.append(firstName.toLowerCase().replaceAll("\\s+", ""));
        
        if (lastName != null && !lastName.isBlank()) {
            username.append("_");
            username.append(lastName.toLowerCase().replaceAll("\\s+", ""));
        }
        
        // ✅ إزالة الأحرف الخاصة
        // Remove special characters
        String cleanUsername = username.toString().replaceAll("[^a-z0-9_]", "");
        
        // ✅ التأكد من الحد الأقصى للطول
        // Ensure maximum length
        if (cleanUsername.length() > 20) {
            cleanUsername = cleanUsername.substring(0, 20);
        }
        
        // ✅ التأكد من الحد الأدنى للطول
        // Ensure minimum length
        if (cleanUsername.length() < 3) {
            cleanUsername = cleanUsername + "123";
        }
        
        return cleanUsername;
    }
}