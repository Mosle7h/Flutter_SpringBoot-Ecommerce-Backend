package com.example.ecommerce.service;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    public Order placeOrder(User user, List<Product> items) {
        // check stock
        for (Product product : items) {
            Product dbProduct = productRepository.findById(product.getId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            if (dbProduct.getStock() < 1) {
                throw new RuntimeException(product.getName() + " is out of stock");
            }
            dbProduct.setStock(dbProduct.getStock() - 1); // decrement
            productRepository.save(dbProduct);
        }

        Order order = new Order();
        order.setUser(user);
        order.setProducts(items);
        order.setTotal(items.stream().mapToDouble(Product::getPrice).sum());

        return orderRepository.save(order);
    }

    public List<Order> getUserOrders(User user) {
        return orderRepository.findByUser(user);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
