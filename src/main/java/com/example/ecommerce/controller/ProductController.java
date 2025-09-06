package com.example.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product("1", "Smartphone", 599.99, 10, "https://via.placeholder.com/150"));
        products.add(new Product("2", "Laptop", 1299.99, 3, "https://via.placeholder.com/150"));
        products.add(new Product("3", "Headphones", 99.99, 0, "https://via.placeholder.com/150"));
        products.add(new Product("4", "Smart Watch", 249.99, 7, "https://via.placeholder.com/150"));
        products.add(new Product("5", "Tablet", 399.99, 2, "https://via.placeholder.com/150"));
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(products);
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        product.setId(String.valueOf(products.size() + 1));
        products.add(product);
        return ResponseEntity.ok(product);
    }

    static class Product {
        private String id;
        private String name;
        private double price;
        private int stock;
        private String imageUrl;

        public Product() {}

        public Product(String id, String name, double price, int stock, String imageUrl) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.stock = stock;
            this.imageUrl = imageUrl;
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        public int getStock() { return stock; }
        public void setStock(int stock) { this.stock = stock; }
        public String getImageUrl() { return imageUrl; }
        public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    }
}