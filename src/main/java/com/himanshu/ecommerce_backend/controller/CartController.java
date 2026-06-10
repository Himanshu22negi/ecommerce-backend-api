package com.himanshu.ecommerce_backend.controller;

import com.himanshu.ecommerce_backend.dto.AddToCartRequest;
import com.himanshu.ecommerce_backend.entity.Cart;
import com.himanshu.ecommerce_backend.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<Cart> addToCart(
            @RequestBody AddToCartRequest request,
            Principal principal
    ) {
        // "Principal" is a Spring Security object that holds the currently logged-in user's email!
        String email = principal.getName();
        
        Cart updatedCart = cartService.addToCart(email, request.getProductId(), request.getQuantity());
        return ResponseEntity.ok(updatedCart);
    }
}