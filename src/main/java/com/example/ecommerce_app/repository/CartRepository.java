package com.example.ecommerce_app.repository;

import com.example.ecommerce_app.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<CartItem, Long> {
    // Custom queries can be added here too
}