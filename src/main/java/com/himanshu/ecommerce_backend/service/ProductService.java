package com.himanshu.ecommerce_backend.service;

import com.himanshu.ecommerce_backend.entity.Product;
import com.himanshu.ecommerce_backend.exception.ResourceNotFoundException;
import com.himanshu.ecommerce_backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Tells Spring this is our business logic class
@RequiredArgsConstructor // Lombok: Automatically generates a constructor to inject our repository
public class ProductService {

    private final ProductRepository productRepository;

    // 1. Create a new product
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // 2. Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 3. Get a single product by ID (with error handling!)
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    // 4. Update an existing product
    public Product updateProduct(Long id, Product productDetails) {
        Product existingProduct = getProductById(id); // Reuses the method above to check if it exists

        existingProduct.setName(productDetails.getName());
        existingProduct.setDescription(productDetails.getDescription());
        existingProduct.setPrice(productDetails.getPrice());
        existingProduct.setStockQuantity(productDetails.getStockQuantity());

        return productRepository.save(existingProduct);
    }

    // 5. Delete a product
    public void deleteProduct(Long id) {
        Product existingProduct = getProductById(id);
        productRepository.delete(existingProduct);
    }
}