package com.johan.OrderAPI.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.johan.OrderAPI.dto.OrderRequest;
import com.johan.OrderAPI.exception.ResorceNotFoundException;
import com.johan.OrderAPI.model.OrderApiModel;
import com.johan.OrderAPI.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @SuppressWarnings("removal")
    @MockBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    private OrderApiModel order1;
    private OrderApiModel order2;

    @BeforeEach
    void setup() {
        order1 = new OrderApiModel();
        order1.setId(1L);
        order1.setCustomerName("Alice");
        order1.setTotal(100.0);

        order2 = new OrderApiModel();
        order2.setId(2L);
        order2.setCustomerName("Bob");
        order2.setTotal(200.5);
    }

    @Test
    void getAllOrders_shouldReturn200WithList() throws Exception {
        Mockito.when(orderService.getAllOrders()).thenReturn(List.of(order1, order2));

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].customerName").value("Alice"))
                .andExpect(jsonPath("$[0].total").value(100.0));

        verify(orderService).getAllOrders();
    }

    @Test
    void getOrderById_shouldReturn200WithOrder() throws Exception {
        Mockito.when(orderService.getOrderById(1L)).thenReturn(order1);

        mockMvc.perform(get("/api/orders/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customerName").value("Alice"))
                .andExpect(jsonPath("$.total").value(100.0));

        verify(orderService).getOrderById(1L);
    }

    @Test
    void getOrderById_whenNotFound_shouldReturn404() throws Exception {
        Mockito.when(orderService.getOrderById(99L))
                .thenThrow(new ResorceNotFoundException("Order not found with ID: 99"));

        mockMvc.perform(get("/api/orders/{id}", 99L))
                .andExpect(status().isNotFound());
                // Si tienes GlobalExceptionHandler y quieres verificar el body:
                // .andExpect(jsonPath("$.message").value(containsString("Order not found")));
    }

    @Test
    void createOrder_shouldReturn201WithCreatedOrder() throws Exception {
        OrderRequest req = new OrderRequest("Charlie", 350.75);
        OrderApiModel created = new OrderApiModel();
        created.setId(10L);
        created.setCustomerName(req.getCustomerName());
        created.setTotal(req.getTotal());

        Mockito.when(orderService.createOrder(any(OrderApiModel.class))).thenReturn(created);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.customerName").value("Charlie"))
                .andExpect(jsonPath("$.total").value(350.75));

        verify(orderService).createOrder(any(OrderApiModel.class));
    }

    @Test
    void updateOrder_shouldReturn200WithUpdatedOrder() throws Exception {
        OrderRequest req = new OrderRequest("Dave", 999.99);
        OrderApiModel updated = new OrderApiModel();
        updated.setId(1L);
        updated.setCustomerName("Dave");
        updated.setTotal(999.99);

        Mockito.when(orderService.updateOrder(eq(1L), any(OrderApiModel.class))).thenReturn(updated);

        mockMvc.perform(put("/api/orders/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customerName").value("Dave"))
                .andExpect(jsonPath("$.total").value(999.99));

        verify(orderService).updateOrder(eq(1L), any(OrderApiModel.class));
    }

    @Test
    void deleteOrder_shouldReturn204() throws Exception {
        doNothing().when(orderService).deleteOrder(1L);

        mockMvc.perform(delete("/api/orders/{id}", 1L))
                .andExpect(status().isNoContent());

        verify(orderService).deleteOrder(1L);
    }
}