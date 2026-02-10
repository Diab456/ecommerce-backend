package com.ecommerce.ecommerce_backend.application.dto.request.cart;

import java.util.Objects;
import java.util.UUID;
public class AddToCartRequest {

    private UUID productId;
    private Integer quantity;
    
    public AddToCartRequest() {}
    
    public AddToCartRequest(UUID productId, Integer quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }
    
    public UUID getProductId() {
        return productId;
    }
    
    public void setProductId(UUID productId) {
        this.productId = productId;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AddToCartRequest that = (AddToCartRequest) o;
        return Objects.equals(productId, that.productId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(productId);
    }
    
    @Override
    public String toString() {
        return "AddToCartRequest{" +
                "productId=" + productId +
                ", quantity=" + quantity +
                '}';
    }

}
