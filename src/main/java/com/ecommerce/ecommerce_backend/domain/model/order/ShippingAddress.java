package com.ecommerce.ecommerce_backend.domain.model.order;

import java.util.Objects;

public class ShippingAddress {
    
    private final String street;
    private final String city;
    private final String state;
    private final String zipCode;
    private final String country;
    private final String phoneNumber;

    private ShippingAddress(String street, String city, String state, 
                           String zipCode, String country, String phoneNumber) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.country = country;
        this.phoneNumber = phoneNumber;
        validate();
    }

    public static ShippingAddress of(String street, String city, String state,
                                    String zipCode, String country, String phoneNumber) {
        return new ShippingAddress(street, city, state, zipCode, country, phoneNumber);
    }

    private void validate() {
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("Street cannot be empty");
        }
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be empty");
        }
        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("Country cannot be empty");
        }
        if (zipCode == null || zipCode.isBlank()) {
            throw new IllegalArgumentException("Zip code cannot be empty");
        }
    }

    public String getStreet() { return street; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getZipCode() { return zipCode; }
    public String getCountry() { return country; }
    public String getPhoneNumber() { return phoneNumber; }

    public String getFullAddress() {
        return String.format("%s, %s, %s %s, %s", 
            street, city, state, zipCode, country);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShippingAddress that = (ShippingAddress) o;
        return Objects.equals(street, that.street) &&
               Objects.equals(city, that.city) &&
               Objects.equals(state, that.state) &&
               Objects.equals(zipCode, that.zipCode) &&
               Objects.equals(country, that.country);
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