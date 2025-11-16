package com.dipto.product.controller;


import com.dipto.product.model.Order;
import com.dipto.product.model.OrderItem;
import com.dipto.product.model.Product;
import com.dipto.product.service.OrderService;
import com.dipto.product.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    private final ProductService productService;


    public OrderController(OrderService orderService, ProductService productService) {
        this.orderService = orderService;
        this.productService = productService;
    }


    // create order from a simple payload
    @PostMapping
    public ResponseEntity<Order> create(@RequestBody CreateOrderRequest req) {
        List<OrderItem> items = req.getItems().stream().map(i -> {
            OrderItem it = new OrderItem();
            Product p = new Product(); p.setId(i.getProductId());
            it.setProduct(p); it.setQuantity(i.getQuantity());
            return it;
        }).collect(Collectors.toList());


        Order order = orderService.createOrder(req.getUserId(), items);
        return ResponseEntity.ok(order);
    }


    @GetMapping("/user/{userId}")
    public List<Order> getByUser(@PathVariable Long userId) { return orderService.getOrdersByUser(userId); }


    @GetMapping("/{id}")
    public ResponseEntity<Order> getOne(@PathVariable Long id) { return orderService.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }

}
