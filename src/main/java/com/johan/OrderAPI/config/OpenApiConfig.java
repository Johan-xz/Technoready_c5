package com.johan.OrderAPI.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

/**
 * Configuration class for Swagger/OpenAPI documentation.
 * <p>
 * Defines the basic metadata displayed in the Swagger UI such as
 * API title, description, version, and contact details.
 * </p>
 *
 * @author Johan
 */


@Configuration
public class OpenApiConfig {
     /**
     * Creates a custom OpenAPI bean with metadata for Swagger documentation.
     *
     * @return an {@link OpenAPI} instance containing the defined metadata
     */
    @Bean
    public OpenAPI customApiConfig() {
        return new OpenAPI()
                .info(new Info()
                    .title("Order Management API")
                    .version("1.1.0")
                    .description("REST API for managing customer orders built with Spring Boot 3 and Java 17.")
                    .contact(new Contact()
                        .name("Johan Gloria")
                        .email("johan@gmail.com")
                        .url("https://github.com/Johan-xz")));
    }
    
}
