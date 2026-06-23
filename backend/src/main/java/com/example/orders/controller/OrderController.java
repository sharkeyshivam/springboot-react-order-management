package com.example.orders.controller;

import com.example.orders.dto.CreateOrderRequest;
import com.example.orders.dto.OrderResponse;
import com.example.orders.entity.OrderStatus;
import com.example.orders.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public List<OrderResponse> getOrders(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) OrderStatus status
    ) {
        return orderService.getOrders(search, status);
    }

    @GetMapping("/{id}")
    public OrderResponse getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    /**
     * Create a new order.
     *
     * This endpoint accepts a {@link CreateOrderRequest} in the request body, validates it
     * (via {@code @Valid}) and delegates creation to the {@link com.example.orders.service.OrderService}.
     * On successful creation the endpoint returns the created {@link OrderResponse} and
     * responds with HTTP 201 (Created).
     *
     * @param request the order creation request payload. Must be a valid {@link CreateOrderRequest}.
     * @return the created order represented as {@link OrderResponse}.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(@Valid @RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }
}
