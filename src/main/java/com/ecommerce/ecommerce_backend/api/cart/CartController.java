package com.ecommerce.ecommerce_backend.api.cart;

import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommerce_backend.application.dto.request.cart.AddToCartRequest;
import com.ecommerce.ecommerce_backend.application.dto.response.cart.CartResponse;
import com.ecommerce.ecommerce_backend.application.dto.response.common.ApiResponse;
import com.ecommerce.ecommerce_backend.application.port.in.CartServicePort;
import com.ecommerce.ecommerce_backend.application.port.in.ProductServicePort;
import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;
import com.ecommerce.ecommerce_backend.infrastructure.config.security.CustomUserDetails;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    
    private final CartServicePort cartService;
    private final ProductServicePort productService;
    
    public CartController(CartServicePort cartService, ProductServicePort productService) {
        this.cartService = cartService;
        this.productService = productService;
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<CartResponse>> getCart(Authentication authentication) {
        UUID userId = extractUserId(authentication);
        Cart cart = cartService.getCart(userId);
        CartResponse response = toCartResponse(cart);
        
        return ResponseEntity.ok(ApiResponse.success(response));
    }
    
    @PostMapping("/items")
    public ResponseEntity<ApiResponse<CartResponse>> addToCart(
            @RequestBody AddToCartRequest request,
            Authentication authentication) {
        
        UUID userId = extractUserId(authentication);
        Product product = productService.getProductById(request.getProductId());
        
        Cart cart = cartService.addToCart(
            userId,
            product.getId(),
            product.getName(),
            product.getPrice(),
            request.getQuantity()
        );
        
        CartResponse response = toCartResponse(cart);
        
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success("Item added to cart", response));
    }
    
    @PutMapping("/items/{itemId}")
    public ResponseEntity<ApiResponse<CartResponse>> updateCartItem(
            @PathVariable UUID itemId,
            @RequestParam int quantity,
            Authentication authentication) {
        
        UUID userId = extractUserId(authentication);
        Cart cart = cartService.updateCartItem(userId, itemId, quantity);
        CartResponse response = toCartResponse(cart);
        
        return ResponseEntity.ok(ApiResponse.success("Cart item updated", response));
    }
    
    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<ApiResponse<CartResponse>> removeFromCart(
            @PathVariable UUID itemId,
            Authentication authentication) {
        
        UUID userId = extractUserId(authentication);
        Cart cart = cartService.removeFromCart(userId, itemId);
        CartResponse response = toCartResponse(cart);
        
        return ResponseEntity.ok(ApiResponse.success("Item removed from cart", response));
    }
    
    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> clearCart(Authentication authentication) {
        UUID userId = extractUserId(authentication);
        cartService.clearCart(userId);
        
        return ResponseEntity.ok(ApiResponse.success("Cart cleared", null));
    }
    
    private UUID extractUserId(Authentication authentication) {
        Object principal = authentication.getPrincipal();
        
        if (principal instanceof CustomUserDetails customUserDetails) {
            return customUserDetails.getUserId();
        }
        
        if (principal instanceof String stringPrincipal) {
            return UUID.fromString(stringPrincipal);
        }
        
        return UUID.fromString(authentication.getName());
    }
    
    private CartResponse toCartResponse(Cart cart) {
        return new CartResponse(
            cart.getId(),
            cart.getUserId(),
            cart.getItems().stream()
                .map(item -> new CartResponse.CartItemResponse(
                    item.getId(),
                    item.getProductId(),
                    item.getProductName(),
                    item.getProductImage(),
                    item.getUnitPrice(),
                    item.getQuantity(),
                    item.getTotalPrice()
                ))
                .collect(Collectors.toList()),
            cart.getTotalAmount(),
            cart.getTotalItems(),
            cart.getCreatedAt(),
            cart.getUpdatedAt()
        );
    }
}