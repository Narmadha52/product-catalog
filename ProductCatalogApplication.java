package com.example.catalog;

import com.example.catalog.entity.Product;
import com.example.catalog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class ProductCatalogApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProductCatalogApplication.class, args);
    }

    @Bean
    CommandLineRunner seed(ProductRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Product("Apple iPhone 15", new BigDecimal("89999.00"), "Mobiles"));
                repo.save(new Product("Samsung Galaxy S24", new BigDecimal("79999.00"), "Mobiles"));
                repo.save(new Product("Sony Headphones WH-1000XM5", new BigDecimal("29990.00"), "Audio"));
                repo.save(new Product("HP Pavilion Laptop", new BigDecimal("65999.00"), "Laptops"));
            }
        };
    }
}
