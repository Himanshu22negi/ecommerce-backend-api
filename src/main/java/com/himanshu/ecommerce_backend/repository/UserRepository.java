package com.himanshu.ecommerce_backend.repository;

import com.himanshu.ecommerce_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Spring Data JPA magic: It automatically writes the SQL query to find a user by their email!
    Optional<User> findByEmail(String email);
    
}