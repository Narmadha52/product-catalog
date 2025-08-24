package com.example.catalog.service;

import com.example.catalog.entity.Product;
import java.util.List;

public interface ProductService {
    Product save(Product product);
    java.util.List<Product> findAll();
    java.util.List<Product> findByCategory(String category);
}
