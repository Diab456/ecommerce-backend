package com.ecommerce.ecommerce_backend.application.dto.request.order;

import java.util.Objects;

public class CreateOrderRequest {
    
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private String phoneNumber;
    private String paymentMethod;
    
    public CreateOrderRequest() {}
    
    public CreateOrderRequest(String street, String city, String state, String zipCode, 
                             String country, String phoneNumber, String paymentMethod) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.country = country;
        this.phoneNumber = phoneNumber;
        this.paymentMethod = paymentMethod;
    }
    
    public String getStreet() {
        return street;
    }
    
    public void setStreet(String street) {
        this.street = street;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getState() {
        return state;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    public String getZipCode() {
        return zipCode;
    }
    
    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CreateOrderRequest that = (CreateOrderRequest) o;
        return Objects.equals(street, that.street) &&
               Objects.equals(city, that.city) &&
               Objects.equals(zipCode, that.zipCode);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(street, city, zipCode);
    }
    
    @Override
    public String toString() {
        return "CreateOrderRequest{" +
                "city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                '}';
    }
}