package com.johan.OrderAPI.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.johan.OrderAPI.exception.ResorceNotFoundException;
import com.johan.OrderAPI.model.OrderApiModel;
import com.johan.OrderAPI.repository.OrderApiRepo;
import com.johan.OrderAPI.service.OrderService;


/**
 * Implementation class for the {@link OrderService} interface.
 * <p>
 * This class provides the concrete logic for performing CRUD operations
 * on {@link OrderApiModel} entities using a {@link OrderApiRepo}.
 * It delegates persistence operations to the repository layer.
 * </p>
 * 
 * <p>
 * All business logic related to Order entities — such as validation,
 * existence checks, and basic transformations — should be handled here.
 * </p>
 * 
 * @author Johan
 * @version 1.0
 */

@Service
public class OrderServiceImpl implements OrderService{
    private final OrderApiRepo orderRepository;
    /**
     * Constructs a new {@code OrderServiceImpl} instance with the given repository.
     *
     * @param orderRepository the repository for performing CRUD operations on orders
     */

    public OrderServiceImpl(OrderApiRepo orderRepository) {
        this.orderRepository = orderRepository;
    }

    /**
     * Retrieves all orders stored in the database.
     *
     * @return a {@link List} of {@link OrderApiModel} representing all orders
     */
    @Override
    public List<OrderApiModel> getAllOrders() {
        return orderRepository.findAll();
    }

    /**
     * Retrieves a specific order by its unique ID.
     * <p>
     * If no order is found with the provided ID, a {@link ResourceNotFoundException}
     * is thrown.
     * </p>
     *
     * @param id the unique identifier of the order
     * @return the {@link OrderApiModel} that matches the given ID
     * @throws ResourceNotFoundException if no order exists with the given ID
     */
    @Override
    public OrderApiModel getOrderById(Long id) {
        return orderRepository.findById(id)
        .orElseThrow(() -> new ResorceNotFoundException("Order not found with ID: " + id));
    }

    /**
     * Creates and saves a new order in the database.
     *
     * @param order the {@link OrderApiModel} entity to be saved
     * @return the saved {@link OrderApiModel}, including any generated ID
     */
    @Override
    public OrderApiModel createOrder(OrderApiModel order) {
        return orderRepository.save(order);
    }

    /**
     * Updates an existing order identified by its ID.
     * <p>
     * This method retrieves the existing order first, then updates its
     * customer name and total value based on the provided {@link OrderApiModel}.
     * </p>
     *
     * @param id    the ID of the order to be updated
     * @param order an {@link OrderApiModel} containing the updated fields
     * @return the updated {@link OrderApiModel} object after saving
     * @throws ResourceNotFoundException if the order with the specified ID does not exist
     */
    @Override
    public OrderApiModel updateOrder(Long id, OrderApiModel order) {
        OrderApiModel existingOrder = getOrderById(id);
        existingOrder.setCustomerName(order.getCustomerName());
        existingOrder.setTotal(order.getTotal());
        return orderRepository.save(existingOrder);
    }
    /**
     * Deletes an order from the database by its ID.
     * <p>
     * If the order does not exist, the underlying repository silently does nothing.
     * </p>
     *
     * @param id the ID of the order to delete
     */
    @Override
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
