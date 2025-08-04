package com.example.ecommerce_app.service;

import com.example.ecommerce_app.entity.Product;
import com.example.ecommerce_app.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepo;
    
    public ProductService(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }
    
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }
    
    public Product addProduct(Product product) {
        return productRepo.save(product);
    }
    
    public Product getProduct(Long id) {
        return productRepo.findById(id).orElse(null);
    }
}

