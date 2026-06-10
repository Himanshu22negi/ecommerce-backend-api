package com.himanshu.ecommerce_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity // Tells Spring this class represents a table in the database
@Table(name = "products") // Names the table "products"
@Data // Lombok: Generates Getters, Setters, toString, etc. automatically
@NoArgsConstructor // Lombok: Generates an empty constructor
@AllArgsConstructor // Lombok: Generates a constructor with all fields
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    // BigDecimal is better than Double for prices to avoid rounding errors!
    @Column(nullable = false)
    private BigDecimal price; 

    @Column(nullable = false)
    private Integer stockQuantity;
}