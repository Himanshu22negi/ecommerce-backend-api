package com.himanshu.ecommerce_backend.service;

import com.himanshu.ecommerce_backend.entity.Cart;
import com.himanshu.ecommerce_backend.entity.CartItem;
import com.himanshu.ecommerce_backend.entity.Product;
import com.himanshu.ecommerce_backend.entity.User;
import com.himanshu.ecommerce_backend.repository.CartRepository;
import com.himanshu.ecommerce_backend.repository.ProductRepository;
import com.himanshu.ecommerce_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public Cart addToCart(String userEmail, Long productId, Integer quantity) {
        // 1. Find the User making the request
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Find the Product they want to buy
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // 3. Find their existing cart, or create a brand new one if it doesn't exist
        Cart cart = cartRepository.findByUser(user).orElse(new Cart());
        if (cart.getUser() == null) {
            cart.setUser(user);
        }

        // 4. Check if the product is already in their cart
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst();

        if (existingItem.isPresent()) {
            // If it is, just increase the quantity (e.g., they had 1 shirt, now they want 3)
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            // If it is not, create a new CartItem and add it to the cart
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            cart.getItems().add(newItem);
        }

        // 5. Save the Cart. 
        // Note: Because we used CascadeType.ALL in our entity, saving the Cart automatically saves the CartItems too!
        return cartRepository.save(cart);
    }
}