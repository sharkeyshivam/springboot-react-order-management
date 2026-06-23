package com.example.orders;

import com.example.orders.entity.Order;
import com.example.orders.entity.OrderStatus;
import com.example.orders.repository.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class OrdersApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrdersApiApplication.class, args);
    }

    @Bean
    CommandLineRunner seedOrders(OrderRepository orderRepository) {
        return args -> {
            if (orderRepository.count() > 0) {
                return;
            }

            orderRepository.saveAll(List.of(
                    new Order(null, "ORD-1001", "Rahul Sharma", "Laptop", 1, new BigDecimal("65000"), OrderStatus.CREATED, LocalDate.now().minusDays(2), "Delhi"),
                    new Order(null, "ORD-1002", "Priya Mehta", "Mobile Phone", 2, new BigDecimal("28000"), OrderStatus.CONFIRMED, LocalDate.now().minusDays(1), "Noida"),
                    new Order(null, "ORD-1003", "Amit Verma", "Headphones", 3, new BigDecimal("2500"), OrderStatus.SHIPPED, LocalDate.now(), "Gurugram"),
                    new Order(null, "ORD-1004", "Neha Singh", "Monitor", 1, new BigDecimal("14500"), OrderStatus.DELIVERED, LocalDate.now().minusDays(5), "Bangalore")
            ));
        };
    }
}
