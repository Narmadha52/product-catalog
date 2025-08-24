package com.example.catalog.controller;

import com.example.catalog.entity.Product;
import com.example.catalog.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/products/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    @PostMapping("/products/add")
    public String saveProduct(@RequestParam String name,
                              @RequestParam BigDecimal price,
                              @RequestParam String category) {
        Product p = new Product(name, price, category);
        service.save(p);
        return "redirect:/products";
    }

    @GetMapping("/products")
    public String listProducts(@RequestParam(required = false) String category,
                               Model model) {
        List<Product> products = (category == null || category.isBlank())
                ? service.findAll()
                : service.findByCategory(category);
        model.addAttribute("products", products);
        model.addAttribute("selectedCategory", category == null ? "" : category);
        return "products";
    }
}
