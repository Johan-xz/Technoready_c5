package com.johan.OrderAPI.exception;

/**
 * Exception class representing a "resource not found" error in the application.
 * <p>
 * This exception is typically thrown when an entity or record (such as an order)
 * cannot be found in the database. It extends {@link RuntimeException}, allowing
 * it to propagate without being explicitly declared.
 * </p>
 *
 * <p>
 * This exception is handled globally by {@link com.johan.OrderApi.exception.GlobalExceptionHandler},
 * which returns a standardized JSON response with HTTP status <b>404 Not Found</b>.
 * </p>
 *
 * <pre>
 * Example usage:
 *
 *     throw new ResourceNotFoundException("Order not found with ID: " + id);
 * </pre>
 *
 * @author Johan
 * @version 1.0
 * @see com.johan.OrderApi.exception.GlobalExceptionHandler
 */

public class ResorceNotFoundException extends RuntimeException {

    /**
     * Constructs a new {@code ResourceNotFoundException} with the specified detail message.
     *
     * @param message the detail message explaining the cause of the exception,
     *                for example: "Order not found with ID: 42"
     */
    
    public ResorceNotFoundException(String message){
        super(message);
    }
}
