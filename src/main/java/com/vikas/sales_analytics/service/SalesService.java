package com.vikas.sales_analytics.service;

import com.vikas.sales_analytics.model.Order;
import com.vikas.sales_analytics.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SalesService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public List<Order> getOrdersByCustomer(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
    
    public Map<String, Object> getSummaryStats() {
        Map<String, Object> stats = new HashMap<>();
        
        long totalOrders = orderRepository.count();
        double totalRevenue = orderRepository.findAll().stream()
            .mapToDouble(order -> order.getOrderAmount() != null ? order.getOrderAmount() : 0.0)
            .sum();
        
        double avgOrderValue = totalOrders > 0 ? totalRevenue / totalOrders : 0.0;
        
        stats.put("total_orders", totalOrders);
        stats.put("total_revenue", totalRevenue);
        stats.put("avg_order_value", avgOrderValue);
        
        return stats;
    }
    
    public List<Map<String, Object>> getTopCustomers() {
        List<Map<String, Object>> result = new ArrayList<>();
        List<Object[]> rawData = orderRepository.getTopCustomers();
        
        for (Object[] row : rawData) {
            Map<String, Object> customer = new HashMap<>();
            customer.put("customer_id", row[0]);
            customer.put("order_count", row[1]);
            customer.put("total_spent", row[2]);
            customer.put("avg_order_value", row[3]);
            result.add(customer);
        }
        
        return result;
    }
    
    public List<Map<String, Object>> getStatsByStatus() {
        List<Map<String, Object>> result = new ArrayList<>();
        List<Object[]> rawData = orderRepository.getOrderStatsByStatus();
        
        for (Object[] row : rawData) {
            Map<String, Object> stat = new HashMap<>();
            stat.put("order_status", row[0]);
            stat.put("count", row[1]);
            stat.put("total_amount", row[2]);
            stat.put("avg_amount", row[3]);
            result.add(stat);
        }
        
        return result;
    }
}