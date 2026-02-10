package com.ecommerce.ecommerce_backend.domain.valueobject;

import java.util.Objects;

/**
 * كائن قيمة للعنوان
 * Address Value Object
 * 
 * يمثل عنوان كامل للشحن أو الفوترة
 * Represents a complete shipping or billing address
 * 
 * Immutable - غير قابل للتغيير
 */
public final class Address {
    
    // =====================
    // الخصائص - Properties
    // =====================
    private final String street;        // الشارع - Street
    private final String city;          // المدينة - City
    private final String state;         // المحافظة/الولاية - State/Province
    private final String zipCode;       // الرمز البريدي - Zip/Postal code
    private final String country;       // الدولة - Country
    private final String phoneNumber;   // رقم الهاتف - Phone number
    
    // =====================
    // Constructor خاص - Private Constructor
    // =====================
    private Address(String street, String city, String state, 
                   String zipCode, String country, String phoneNumber) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.country = country;
        this.phoneNumber = phoneNumber;
        validate();
    }
    
    // =====================
    // Factory Method
    // =====================
    
    /**
     * إنشاء كائن عنوان
     * Create Address object
     */
    public static Address of(String street, String city, String state,
                            String zipCode, String country, String phoneNumber) {
        return new Address(street, city, state, zipCode, country, phoneNumber);
    }
    
    // =====================
    // Domain Validation
    // =====================
    private void validate() {
        // ✅ التحقق من الشارع - Validate street
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("Street cannot be empty");
        }
        if (street.length() > 200) {
            throw new IllegalArgumentException("Street is too long (max 200 characters)");
        }
        
        // ✅ التحقق من المدينة - Validate city
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be empty");
        }
        if (city.length() > 100) {
            throw new IllegalArgumentException("City is too long (max 100 characters)");
        }
        
        // ✅ التحقق من الدولة - Validate country
        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("Country cannot be empty");
        }
        if (country.length() > 100) {
            throw new IllegalArgumentException("Country is too long (max 100 characters)");
        }
        
        // ✅ التحقق من الرمز البريدي - Validate zip code
        if (zipCode == null || zipCode.isBlank()) {
            throw new IllegalArgumentException("Zip code cannot be empty");
        }
        if (!zipCode.matches("^[A-Za-z0-9\\s-]{3,10}$")) {
            throw new IllegalArgumentException("Invalid zip code format");
        }
        
        // ✅ التحقق من رقم الهاتف (اختياري)
        // Validate phone number (optional)
        if (phoneNumber != null && !phoneNumber.isBlank()) {
            if (!phoneNumber.matches("^[+]?[0-9\\s-]{10,20}$")) {
                throw new IllegalArgumentException("Invalid phone number format");
            }
        }
    }
    
    // =====================
    // Domain Behavior
    // =====================
    
    /**
     * الحصول على العنوان الكامل
     * Get full address as string
     */
    public String getFullAddress() {
        StringBuilder sb = new StringBuilder();
        sb.append(street).append(", ");
        sb.append(city);
        
        if (state != null && !state.isBlank()) {
            sb.append(", ").append(state);
        }
        
        sb.append(" ").append(zipCode);
        sb.append(", ").append(country);
        
        return sb.toString();
    }
    
    /**
     * الحصول على العنوان المختصر (مدينة، دولة)
     * Get short address (city, country)
     */
    public String getShortAddress() {
        return city + ", " + country;
    }
    
    /**
     * هل العنوان في دولة معينة
     * Is address in specific country
     */
    public boolean isInCountry(String countryName) {
        return this.country.equalsIgnoreCase(countryName);
    }
    
    // =====================
    // Getters
    // =====================
    public String getStreet() {
        return street;
    }
    
    public String getCity() {
        return city;
    }
    
    public String getState() {
        return state;
    }
    
    public String getZipCode() {
        return zipCode;
    }
    
    public String getCountry() {
        return country;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    // =====================
    // Object Methods
    // =====================
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(street, address.street) &&
               Objects.equals(city, address.city) &&
               Objects.equals(state, address.state) &&
               Objects.equals(zipCode, address.zipCode) &&
               Objects.equals(country, address.country);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(street, city, state, zipCode, country);
    }
    
    @Override
    public String toString() {
        return getFullAddress();
    }
}