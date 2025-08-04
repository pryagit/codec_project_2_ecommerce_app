package com.example.ecommerce_app.entity;

import lombok.Data;
import jakarta.persistence.*;

@Entity
@Data
public class CartItem {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    private Long productId;
    private int quantity;
    
    public CartItem(Long id, Long productId, int quantity) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
    }
    
    public CartItem() {
    }
    
    public Long getId() {
        return id;
    }
    
    public Long getProductId() {
        return productId;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

