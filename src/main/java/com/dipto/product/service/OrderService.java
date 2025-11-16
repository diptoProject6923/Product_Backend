package com.dipto.product.service;

import com.dipto.product.model.Order;
import com.dipto.product.model.OrderItem;
import com.dipto.product.model.Product;
import com.dipto.product.model.User;
import com.dipto.product.repository.OrderRepository;
import com.dipto.product.repository.ProductRepository;
import com.dipto.product.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;


    public OrderService(OrderRepository orderRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }


    @Transactional
    public Order createOrder(Long userId, List<OrderItem> items) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Order order = new Order();
        order.setUser(user);


        double total = 0.0;
        for (OrderItem it : items) {
            Product product = productRepository.findById(it.getProduct().getId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + it.getProduct().getId()));


            if (product.getStockQuantity() < it.getQuantity()) {
                throw new RuntimeException("Not enough stock for product: " + product.getName());
            }


// reduce stock
            product.setStockQuantity(product.getStockQuantity() - it.getQuantity());
            productRepository.save(product);


// snapshot price
            it.setPrice(product.getPrice());
            it.setOrder(order);
            total += it.getPrice() * it.getQuantity();
        }


        order.setItems(items);
        order.setTotalAmount(total);
        return orderRepository.save(order);
    }


    public List<Order> getOrdersByUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return orderRepository.findByUser(user);
    }


    public Optional<Order> findById(Long id) { return orderRepository.findById(id); }
}
