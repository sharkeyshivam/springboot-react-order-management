package com.example.orders.repository;

import com.example.orders.entity.Order;
import com.example.orders.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderNumber(String orderNumber);

    List<Order> findByStatus(OrderStatus status);

    @Query("""
            SELECT o FROM CustomerOrder o
            WHERE LOWER(o.orderNumber) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(o.customerName) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(o.productName) LIKE LOWER(CONCAT('%', :search, '%'))
            ORDER BY o.id DESC
            """)
    List<Order> searchOrders(@Param("search") String search);
}
