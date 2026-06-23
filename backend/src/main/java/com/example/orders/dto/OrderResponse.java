package com.example.orders.dto;

import com.example.orders.entity.Order;
import com.example.orders.entity.OrderStatus;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Builder
public class OrderResponse {
    private Long id;
    private String orderNumber;
    private String customerName;
    private String productName;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private LocalDate orderDate;
    private String deliveryAddress;

    public static OrderResponse from(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .customerName(order.getCustomerName())
                .productName(order.getProductName())
                .quantity(order.getQuantity())
                .price(order.getPrice())
                .totalAmount(order.getPrice().multiply(BigDecimal.valueOf(order.getQuantity())))
                .status(order.getStatus())
                .orderDate(order.getOrderDate())
                .deliveryAddress(order.getDeliveryAddress())
                .build();
    }
}
