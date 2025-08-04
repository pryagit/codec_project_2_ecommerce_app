package com.example.ecommerce_app.controller;

import com.example.ecommerce_app.entity.Product;
import com.example.ecommerce_app.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    
    @GetMapping
    public List<Product> getAll() {
        return productService.getAllProducts();
    }
    
    @PostMapping
    public Product add(@RequestBody Product product) {
        return productService.addProduct(product);
    }
    
    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return productService.getProduct(id);
    }
}
