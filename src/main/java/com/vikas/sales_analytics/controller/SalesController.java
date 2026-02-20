package com.vikas.sales_analytics.controller;

import com.vikas.sales_analytics.model.Order;
import com.vikas.sales_analytics.service.SalesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin(origins = "*")
public class SalesController {
    
    @Autowired
    private SalesService salesService;
    
    // Health check endpoint
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
            "status", "UP",
            "service", "Sales Analytics API",
            "version", "1.0.0"
        ));
    }
    
    // Create new order
    @PostMapping("/orders")
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        Order createdOrder = salesService.createOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }
    
    // Get all orders
    @GetMapping("/orders")
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = salesService.getAllOrders();
        return ResponseEntity.ok(orders);
    }
    
    // Get orders by customer
    @GetMapping("/orders/customer/{customerId}")
    public ResponseEntity<List<Order>> getOrdersByCustomer(@PathVariable String customerId) {
        List<Order> orders = salesService.getOrdersByCustomer(customerId);
        return ResponseEntity.ok(orders);
    }
    
    // Get summary statistics
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getSummary() {
        Map<String, Object> stats = salesService.getSummaryStats();
        return ResponseEntity.ok(stats);
    }
    
    // Get top customers
    @GetMapping("/top-customers")
    public ResponseEntity<List<Map<String, Object>>> getTopCustomers() {
        List<Map<String, Object>> customers = salesService.getTopCustomers();
        return ResponseEntity.ok(customers);
    }
    
    // Get statistics by order status
    @GetMapping("/stats-by-status")
    public ResponseEntity<List<Map<String, Object>>> getStatsByStatus() {
        List<Map<String, Object>> stats = salesService.getStatsByStatus();
        return ResponseEntity.ok(stats);
    }
}