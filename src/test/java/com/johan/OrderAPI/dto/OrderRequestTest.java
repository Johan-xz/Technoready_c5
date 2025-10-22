package com.johan.OrderAPI.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderRequestTest {

    @Test
    void testAllArgsConstructorAndGetters() {
        // Given
        OrderRequest orderRequest = new OrderRequest("Juan", 150.0);

        // Then
        assertEquals("Juan", orderRequest.getCustomerName());
        assertEquals(150.0, orderRequest.getTotal());
    }

    @Test
    void testNoArgsConstructorAndSetters() {
        // Given
        OrderRequest orderRequest = new OrderRequest();

        // When
        orderRequest.setCustomerName("Maria");
        orderRequest.setTotal(200.5);

        // Then
        assertEquals("Maria", orderRequest.getCustomerName());
        assertEquals(200.5, orderRequest.getTotal());
    }

    @Test
    void testEqualsAndHashCode() {
        // Given
        OrderRequest order1 = new OrderRequest("Carlos", 300.0);
        OrderRequest order2 = new OrderRequest("Carlos", 300.0);
        OrderRequest order3 = new OrderRequest("Sofia", 250.0);

        // Then
        assertEquals(order1, order2);
        assertNotEquals(order1, order3);
        assertEquals(order1.hashCode(), order2.hashCode());
    }

    @Test
    void testToStringContainsFields() {
        OrderRequest order = new OrderRequest("Pedro", 500.0);

        String toString = order.toString();

        assertTrue(toString.contains("Pedro"));
        assertTrue(toString.contains("500.0"));
    }
}