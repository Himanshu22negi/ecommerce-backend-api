package com.himanshu.ecommerce_backend.controller;

import com.himanshu.ecommerce_backend.entity.Order;
import com.himanshu.ecommerce_backend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(Principal principal) {
        // Magically get the user's email from their JWT wristband!
        String email = principal.getName();
        
        Order newOrder = orderService.placeOrder(email);
        return new ResponseEntity<>(newOrder, HttpStatus.CREATED);
    }
}