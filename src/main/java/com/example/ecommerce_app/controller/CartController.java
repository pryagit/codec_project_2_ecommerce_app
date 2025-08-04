package com.example.ecommerce_app.controller;

import com.example.ecommerce_app.entity.CartItem;
import com.example.ecommerce_app.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartService cartService;
    
    @GetMapping
    public List<CartItem> viewCart() {
        return cartService.viewCart();
    }
    
    @PostMapping
    public CartItem addToCart(@RequestBody CartItem item) {
        return cartService.addToCart(item);
    }
    
    @PostMapping("/checkout")
    public String checkout() {
        cartService.clearCart();
        return "Payment Successful. Cart Cleared!";
    }
}
