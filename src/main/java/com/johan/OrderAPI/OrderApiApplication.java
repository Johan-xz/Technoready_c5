package com.johan.OrderAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/**
 * Main entry point for the OrderAPI application.
 * <p>
 * This class bootstraps the Spring Boot application and starts 
 * the embedded Tomcat server.
 * </p>
 * 
 * @author Johan
 * @version 1.0
 */
@SpringBootApplication
public class OrderApiApplication {
	 /**
     * Starts the OrderAPI Spring Boot application.
     *
     * @param args command-line arguments passed when running the application
     */

	public static void main(String[] args) {
		SpringApplication.run(OrderApiApplication.class, args);
	}

}
