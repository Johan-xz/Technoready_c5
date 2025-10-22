package com.johan.OrderAPI.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.johan.OrderAPI.dto.OrderRequest;
import com.johan.OrderAPI.model.OrderApiModel;
import com.johan.OrderAPI.service.OrderService;

/**
 * REST controller for managing customer orders.
 * <p>
 * Provides endpoints to perform CRUD operations on orders.
 * </p>
 * 
 * @author Johan
 */

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    /**
     * Constructs the OrderController with the required {@link OrderService}.
     *
     * @param orderService the service layer to handle order operations
     */
    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    /**
     * Constructs the OrderController with the required {@link OrderService}.
     *
     * @param orderService the service layer to handle order operations
     */
    @GetMapping
    public ResponseEntity<List<OrderApiModel>> getAllOrders(){
        List<OrderApiModel> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    /**
     * Retrieves an order by its ID.
     *
     * @param id the ID of the order
     * @return the order with the specified ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<OrderApiModel> getOrderById(@PathVariable Long id){
        OrderApiModel order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    /**
     * Creates a new customer order.
     * <p>
     * This endpoint receives a JSON payload representing the order
     * details (customer name and total amount), converts it to an
     * {@link OrderApiModel} entity, and saves it into the database via
     * {@link com.johan.orderapi.service.OrderService}.
     * </p>
     *
     * @param orderRequest the {@link com.johan.OrderRequestTest.dto.OrderRequest}
     *                     containing the information of the order to create
     * @return a {@link ResponseEntity} containing the newly created
     *         {@link OrderApiModel} and an HTTP status of {@code 201 CREATED}
     *
     * @see com.johan.orderapi.model.OrderApiModel
     * @see com.johan.OrderRequestTest.dto.OrderRequest
     */
    @PostMapping
    public ResponseEntity<OrderApiModel> createOrder(@RequestBody OrderRequest orderRequest){
        OrderApiModel newOrder = new OrderApiModel();
        newOrder.setCustomerName(orderRequest.getCustomerName());
        newOrder.setTotal(orderRequest.getTotal());

        OrderApiModel createOrder = orderService.createOrder(newOrder);
        return new ResponseEntity<>(createOrder, HttpStatus.CREATED);  
    }
    /**
     * Updates an existing order by its ID.
     * <p>
     * This endpoint allows modifying the customer name and total
     * value of an existing {@link OrderApiModel}. It first checks
     * if the order exists, then applies the updates and saves
     * the result.
     * </p>
     *
     * @param id            the unique identifier of the order to update
     * @param orderRequest  the {@link com.johan.OrderRequestTest.dto.OrderRequest}
     *                      containing the updated customer name and total
     * @return a {@link ResponseEntity} with the updated {@link OrderApiModel}
     *         and an HTTP status code {@code 200 OK}
     *
     * @throws com.johan.orderapi.exception.ResourceNotFoundException
     *         if no order is found with the given ID
     *
     * @see com.johan.orderapi.model.OrderApiModel
     * @see com.johan.OrderRequestTest.dto.OrderRequest
     */
    @PutMapping("/{id}")
    public ResponseEntity<OrderApiModel> updateOrder(@PathVariable Long id, @RequestBody OrderRequest orderRequest){
        OrderApiModel updatedOrder = new OrderApiModel();
        updatedOrder.setCustomerName(orderRequest.getCustomerName());
        updatedOrder.setTotal(orderRequest.getTotal());

        OrderApiModel result = orderService.updateOrder(id, updatedOrder);
        return ResponseEntity.ok(result);
    }

    /**
     * Deletes an order by its ID.
     * <p>
     * This endpoint removes an existing {@link OrderApiModel} from the
     * database. If the order does not exist, a
     * {@link com.johan.orderapi.exception.ResourceNotFoundException} is thrown.
     * </p>
     *
     * @param id the unique identifier of the order to delete
     * @return a {@link ResponseEntity} with HTTP status {@code 204 NO CONTENT}
     *         if the deletion is successful
     *
     * @throws com.johan.orderapi.exception.ResourceNotFoundException
     *         if no order is found with the given ID
     *
     * @see com.johan.orderapi.model.OrderApiModel
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id){
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}
