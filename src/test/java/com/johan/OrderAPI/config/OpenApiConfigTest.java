package com.johan.OrderAPI.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OpenApiConfigTest {

    @Test
    void customApiConfig_shouldBuildOpenApiWithExpectedInfo() {
        // Arrange
        OpenApiConfig config = new OpenApiConfig();

        // Act
        OpenAPI openAPI = config.customApiConfig();

        // Assert
        assertNotNull(openAPI);
        assertNotNull(openAPI.getInfo());

        Info info = openAPI.getInfo();
        assertEquals("Order Management API", info.getTitle());
        assertEquals("1.1.0", info.getVersion()); // Ajusta si cambias la versión
        assertTrue(info.getDescription().contains("REST API for managing customer orders"));

        assertNotNull(info.getContact());
        assertEquals("Johan Gloria", info.getContact().getName());
        assertEquals("johan@gmail.com", info.getContact().getEmail());
        assertEquals("https://github.com/Johan-xz", info.getContact().getUrl());
    }
}