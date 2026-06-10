package com.himanshu.ecommerce_backend.repository;

import com.himanshu.ecommerce_backend.entity.Order;
import com.himanshu.ecommerce_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    // Custom method to fetch all past orders for a specific user
    List<Order> findByUser(User user);

@Query("SELECT SUM(o.totalAmount) FROM Order o")
    BigDecimal sumTotalSales();
}