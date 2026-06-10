package com.himanshu.ecommerce_backend.repository;

import com.himanshu.ecommerce_backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Tells Spring this is a data access component
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // You do not need to write any methods here right now!
}