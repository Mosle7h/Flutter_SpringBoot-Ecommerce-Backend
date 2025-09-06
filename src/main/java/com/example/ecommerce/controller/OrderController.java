package com.example.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private List<Order> orders = new ArrayList<>();

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orders);
    }

    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody Order order) {
        order.setId(String.valueOf(orders.size() + 1));
        order.setDate(LocalDateTime.now());
        orders.add(order);
        return ResponseEntity.ok(order);
    }

    static class Order {
        private String id;
        private LocalDateTime date;
        private List<Product> products;
        private double total;

        public Order() {}

        public Order(String id, LocalDateTime date, List<Product> products, double total) {
            this.id = id;
            this.date = date;
            this.products = products;
            this.total = total;
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public LocalDateTime getDate() { return date; }
        public void setDate(LocalDateTime date) { this.date = date; }
        public List<Product> getProducts() { return products; }
        public void setProducts(List<Product> products) { this.products = products; }
        public double getTotal() { return total; }
        public void setTotal(double total) { this.total = total; }
    }

    // Inner Product class for Order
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