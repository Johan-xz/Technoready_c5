package com.johan.OrderAPI.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

class OrderApiModelTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        OrderApiModel order = new OrderApiModel();
        order.setId(1L);
        order.setCustomerName("Alice");
        order.setTotal(123.45);

        assertEquals(1L, order.getId());
        assertEquals("Alice", order.getCustomerName());
        assertEquals(123.45, order.getTotal());
    }

    @Test
    void testAllArgsConstructorAndGetters() {
        OrderApiModel order = new OrderApiModel(2L, "Bob", 200.0);

        assertEquals(2L, order.getId());
        assertEquals("Bob", order.getCustomerName());
        assertEquals(200.0, order.getTotal());
    }

    @Test
    void testEqualsAndHashCode() {
        OrderApiModel a = new OrderApiModel(3L, "Carol", 300.0);
        OrderApiModel b = new OrderApiModel(3L, "Carol", 300.0);
        OrderApiModel c = new OrderApiModel(4L, "Dave", 400.0);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
    }

    @Test
    void testToStringContainsFields() {
        OrderApiModel order = new OrderApiModel(5L, "Eve", 500.0);
        String s = order.toString();

        assertTrue(s.contains("5"));
        assertTrue(s.contains("Eve"));
        assertTrue(s.contains("500.0"));
    }

    // Verificaciones básicas de anotaciones JPA mediante reflexión

    @Test
    void testEntityAnnotationPresent() {
        assertTrue(OrderApiModel.class.isAnnotationPresent(Entity.class),
                "@Entity debe estar presente en OrderApiModel");
    }

    @Test
    void testIdAndGeneratedValueAnnotationsOnId() throws NoSuchFieldException {
        Field idField = OrderApiModel.class.getDeclaredField("id");

        assertNotNull(idField.getAnnotation(Id.class), "@Id debe estar en el campo id");

        GeneratedValue gv = idField.getAnnotation(GeneratedValue.class);
        assertNotNull(gv, "@GeneratedValue debe estar en el campo id");
        assertEquals(GenerationType.IDENTITY, gv.strategy(),
                "La estrategia de @GeneratedValue debe ser IDENTITY");
    }
}