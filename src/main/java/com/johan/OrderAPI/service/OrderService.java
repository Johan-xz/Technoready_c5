package com.johan.OrderAPI.service;

import java.util.List;

import com.johan.OrderAPI.model.OrderApiModel;

/**
 * Service interface that defines the contract for managing {@link OrderApiModel} entities.
 * <p>
 * This interface declares the CRUD operations for orders, including methods to
 * retrieve, create, update, and delete order records.
 * </p>
 * <p>
 * The actual implementation of this interface is provided by
 * {@link com.johan.OrderApi.service.impl.OrderServiceImpl}, which interacts with
 * the persistence layer through the {@link com.johan.OrderApi.repository.OrderApiRepo}.
 * </p>
 *
 * @author Johan
 * @version 1.0
 */
public interface OrderService {
    /**
     * Retrieves all orders stored in the database.
     *
     * @return a {@link List} containing all {@link OrderApiModel} entities
     */
    List<OrderApiModel> getAllOrders();

     /**
     * Retrieves a single order by its unique ID.
     * <p>
     * If an order with the specified ID does not exist, the implementing class
     * should throw a {@link com.johan.OrderApi.exception.ResourceNotFoundException}.
     * </p>
     *
     * @param id the unique identifier of the order
     * @return the {@link OrderApiModel} corresponding to the provided ID
     */
    OrderApiModel getOrderById(Long id);

    /**
     * Creates a new order and saves it to the database.
     *
     * @param order the {@link OrderApiModel} object containing the order details
     * @return the newly created {@link OrderApiModel}, including its generated ID
     */
    OrderApiModel createOrder(OrderApiModel order);

     /**
     * Updates an existing order identified by its ID.
     * <p>
     * The implementing class should ensure that the order exists; otherwise,
     * a {@link com.johan.OrderApi.exception.ResourceNotFoundException} should be thrown.
     * </p>
     *
     * @param id    the ID of the order to be updated
     * @param order an {@link OrderApiModel} containing the updated information
     * @return the updated {@link OrderApiModel} after the modifications are saved
     */
    OrderApiModel updateOrder(Long id, OrderApiModel order);

    /**
     * Deletes an existing order by its unique ID.
     * <p>
     * The implementing class should verify the existence of the order before
     * deletion, or silently ignore if the order is not found.
     * </p>
     *
     * @param id the unique identifier of the order to remove
     */
    void deleteOrder(Long id);
    
}