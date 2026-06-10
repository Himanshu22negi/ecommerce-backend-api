package com.himanshu.ecommerce_backend.controller;

import com.himanshu.ecommerce_backend.entity.Product;
import com.himanshu.ecommerce_backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Tells Spring this class handles HTTP web requests and returns JSON
@RequestMapping("/api/products") // Sets the base URL for all endpoints in this class
@RequiredArgsConstructor // Lombok: Auto-injects our ProductService!
public class ProductController {

    private final ProductService productService;

    // CUSTOMER FEATURE: Browse Products
    // GET: http://localhost:8080/api/products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // CUSTOMER FEATURE: View Single Product
    // GET: http://localhost:8080/api/products/1
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // ADMIN FEATURE: Add Product
    // POST: http://localhost:8080/api/products
   
}