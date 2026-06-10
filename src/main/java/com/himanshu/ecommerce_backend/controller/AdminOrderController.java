package com.himanshu.ecommerce_backend.controller;

import com.himanshu.ecommerce_backend.entity.Order;
import com.himanshu.ecommerce_backend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/orders") // Notice the specific /admin/ path!
@RequiredArgsConstructor
public class AdminOrderController {

    private final OrderService orderService;

    // View ALL incoming orders
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // Change order status (e.g., from PENDING to SHIPPED)
    @PutMapping("/{orderId}/status")
    public ResponseEntity<Order> updateOrderStatus(
            @PathVariable Long orderId, 
            @RequestParam String status
    ) {
        return ResponseEntity.ok(orderService.updateOrderStatus(orderId, status));
    }
}