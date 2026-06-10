package com.himanshu.ecommerce_backend.repository;

import com.himanshu.ecommerce_backend.entity.Cart;
import com.himanshu.ecommerce_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    // Custom method to easily grab a cart if we know who the user is
    Optional<Cart> findByUser(User user);
}