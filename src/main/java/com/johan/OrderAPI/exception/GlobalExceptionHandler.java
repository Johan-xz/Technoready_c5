package com.johan.OrderAPI.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Global exception handler for the OrderAPI application.
 * <p>
 * This class provides centralized exception handling across all controllers
 * using Spring's {@link ControllerAdvice} annotation. It captures and processes
 * specific exception types thrown during request execution, returning structured,
 * user-friendly error responses in JSON format.
 * </p>
 *
 * <p>
 * Handled exception types:
 * <ul>
 *   <li>{@link ResourceNotFoundException} — Thrown when a requested entity cannot be found in the database.</li>
 *   <li>{@link MethodArgumentNotValidException} — Thrown when validation on a request body fails.</li>
 *   <li>{@link Exception} — Generic fallback handler for unexpected exceptions.</li>
 * </ul>
 * </p>
 *
 * <p>
 * Each response includes a JSON body with the following standard fields:
 * <ul>
 *   <li><b>timestamp</b>: When the error occurred.</li>
 *   <li><b>status</b>: HTTP status code (e.g., 400, 404, 500).</li>
 *   <li><b>error</b>: Short error type label (e.g., "Not Found").</li>
 *   <li><b>message</b>: Detailed error message or validation errors.</li>
 * </ul>
 * </p>
 *
 * <pre>
 * Example error response:
 * {
 *   "timestamp": "2025-03-26T22:35:15.725",
 *   "status": 404,
 *   "error": "Not Found",
 *   "message": "Order not found with ID: 99"
 * }
 * </pre>
 *
 * @author Johan
 * @version 1.0
 * @see com.johan.OrderApi.exception.ResourceNotFoundException
 * @see org.springframework.web.bind.MethodArgumentNotValidException
 */

@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles exceptions of type {@link ResourceNotFoundException}.
     * <p>
     * Returns an HTTP 404 (Not Found) response with details about the
     * requested resource that could not be found.
     * </p>
     *
     * @param ex the {@link ResourceNotFoundException} thrown when an entity is not found
     * @return a {@link ResponseEntity} containing a JSON map with error details and a 404 status
     */
    @ExceptionHandler(ResorceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResorceNotFoundException ex){
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.NOT_FOUND.value());
        body.put("error", "Not found");
        body.put("message", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }


    /**
     * Handles exceptions of type {@link MethodArgumentNotValidException}.
     * <p>
     * This method is triggered when the validation of an incoming request body fails. 
     * It is commonly caused by invalid or missing fields in a DTO annotated with 
     * Jakarta validation constraints (e.g., {@code @NotBlank}, {@code @NotNull}, {@code @Positive}).
     * </p>
     *
     * <p>
     * The response includes detailed information about each field that failed validation:
     * <ul>
     *   <li><b>timestamp</b> — The date and time when the error occurred.</li>
     *   <li><b>status</b> — The HTTP status code, set to {@code 400 Bad Request}.</li>
     *   <li><b>error</b> — A description of the error type ("Validation error").</li>
     *   <li><b>message</b> — A map of field names and their corresponding validation error messages.</li>
     * </ul>
     * </p>
     *
     * <pre>
     * Example JSON Response:
     * {
     *   "timestamp": "2025-03-26T22:45:05.123",
     *   "status": 400,
     *   "error": "Validation error",
     *   "message": {
     *       "customerName": "must not be blank",
     *       "total": "must be greater than zero"
     *   }
     * }
     * </pre>
     *
     * @param ex the {@link MethodArgumentNotValidException} that contains details about validation errors
     * @return a {@link ResponseEntity} containing a structured JSON response body and HTTP 400 (Bad Request) status
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("error","Validation error");

        Map<String, String> validationErrors = new HashMap<>();
        ex.getBindingResult()
            .getFieldErrors()
            .forEach(error -> validationErrors.put(error.getField(), error.getDefaultMessage()));

        body.put("message", validationErrors);
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles all uncaught or unexpected exceptions that occur during the execution
     * of the application.
     * <p>
     * This is a global fallback handler that captures any {@link Exception} not explicitly
     * handled by other {@link ExceptionHandler} methods. It ensures that the client receives
     * a consistent JSON error response instead of a stack trace or default server error page.
     * </p>
     *
     * <p>
     * The JSON response includes the following fields:
     * <ul>
     *     <li><b>timestamp</b> — The exact moment when the error occurred.</li>
     *     <li><b>status</b> — The HTTP status code (always {@code 500}).</li>
     *     <li><b>error</b> — A short description of the issue ("Internal Server Error").</li>
     *     <li><b>message</b> — The message from the thrown exception, returned by {@code ex.getMessage()}.</li>
     * </ul>
     * </p>
     *
     * <pre>
     * Example JSON response:
     * {
     *   "timestamp": "2025-03-26T23:10:42.857",
     *   "status": 500,
     *   "error": "Internal Server Error",
     *   "message": "Unexpected error while processing request"
     * }
     * </pre>
     *
     * @param ex the caught {@link Exception} that triggered this handler
     * @return a {@link ResponseEntity} containing a structured JSON error response 
     *         and the HTTP status {@link HttpStatus#INTERNAL_SERVER_ERROR}
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        body.put("error", "Internal Server Error");
        body.put("message", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
}
