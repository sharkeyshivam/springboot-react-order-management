package com.example.orders.controller;

import com.example.orders.dto.CreateOrderRequest;
import com.example.orders.dto.OrderResponse;
import com.example.orders.entity.OrderStatus;
import com.example.orders.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@org.junit.jupiter.api.extension.ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class OrderControllerTest {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderController orderController;

    @org.junit.jupiter.api.BeforeEach
    void setup() {
        mockMvc = org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup(orderController).build();
    }

    @Test
    void getOrders_withoutParams_returnsList() throws Exception {
        OrderResponse resp = OrderResponse.builder()
                .id(1L)
                .orderNumber("ORD-001")
                .customerName("Alice")
                .productName("Widget")
                .quantity(2)
                .price(new BigDecimal("10.00"))
                .totalAmount(new BigDecimal("20.00"))
                .status(OrderStatus.CREATED)
                .orderDate(LocalDate.now())
                .deliveryAddress("123 Main St")
                .build();

        Mockito.when(orderService.getOrders(null, null)).thenReturn(List.of(resp));

        mockMvc.perform(get("/api/orders").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].customerName", is("Alice")));
    }

    @Test
    void getOrderById_returnsOrder() throws Exception {
        OrderResponse resp = OrderResponse.builder()
                .id(5L)
                .orderNumber("ORD-005")
                .customerName("Bob")
                .productName("Gadget")
                .quantity(1)
                .price(new BigDecimal("15.00"))
                .totalAmount(new BigDecimal("15.00"))
                .status(OrderStatus.CONFIRMED)
                .orderDate(LocalDate.now())
                .deliveryAddress("456 Other St")
                .build();

        Mockito.when(orderService.getOrderById(5L)).thenReturn(resp);

        mockMvc.perform(get("/api/orders/5").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(5)))
                .andExpect(jsonPath("$.orderNumber", is("ORD-005")));
    }

    @Test
    void createOrder_validRequest_returnsCreated() throws Exception {
        CreateOrderRequest req = new CreateOrderRequest();
        req.setCustomerName("Charlie");
        req.setProductName("Thingamajig");
        req.setQuantity(3);
        req.setPrice(new BigDecimal("7.50"));
        req.setDeliveryAddress("789 Side St");

        OrderResponse resp = OrderResponse.builder()
                .id(10L)
                .orderNumber("ORD-010")
                .customerName(req.getCustomerName())
                .productName(req.getProductName())
                .quantity(req.getQuantity())
                .price(req.getPrice())
                .totalAmount(req.getPrice().multiply(BigDecimal.valueOf(req.getQuantity())))
                .status(OrderStatus.CREATED)
                .orderDate(LocalDate.now())
                .deliveryAddress(req.getDeliveryAddress())
                .build();

        Mockito.when(orderService.createOrder(any(CreateOrderRequest.class))).thenReturn(resp);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(10)))
                .andExpect(jsonPath("$.orderNumber", is("ORD-010")));
    }

    @Test
    void createOrder_invalidRequest_missingCustomerName_returnsBadRequest() throws Exception {
        // missing customerName should trigger validation error
        String invalidJson = "{\"productName\":\"X\",\"quantity\":1,\"price\":1.0,\"deliveryAddress\":\"Addr\"}";

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest());
    }
}
