package com.vikas.sales_analytics.repository;

import com.vikas.sales_analytics.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    List<Order> findByCustomerId(String customerId);
    
    List<Order> findByOrderStatus(String status);
    
    @Query(value = """
        SELECT 
            customer_id,
            COUNT(*) as order_count,
            SUM(order_amount) as total_spent,
            AVG(order_amount) as avg_order_value
        FROM orders
        GROUP BY customer_id
        HAVING COUNT(*) >= 2
        ORDER BY total_spent DESC
        LIMIT 10
        """, nativeQuery = true)
    List<Object[]> getTopCustomers();
    
    @Query(value = """
        SELECT 
            order_status,
            COUNT(*) as count,
            SUM(order_amount) as total_amount,
            AVG(order_amount) as avg_amount
        FROM orders
        GROUP BY order_status
        ORDER BY count DESC
        """, nativeQuery = true)
    List<Object[]> getOrderStatsByStatus();
}