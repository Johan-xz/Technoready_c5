package com.johan.OrderAPI.service.impl;

import java.util.List;

import com.johan.OrderAPI.exception.ResorceNotFoundException;
import com.johan.OrderAPI.model.OrderApiModel;
import com.johan.OrderAPI.repository.OrderApiRepo;
import com.johan.OrderAPI.service.OrderService;

public class OrderServiceImpl implements OrderService{
    private final OrderApiRepo orderRepository;

    public OrderServiceImpl(OrderApiRepo orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<OrderApiModel> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public OrderApiModel getOrderById(Long id) {
        return orderRepository.findById(id)
        .orElseThrow(() -> new ResorceNotFoundException("Order not found with ID: " + id));
    }

    @Override
    public OrderApiModel createOrder(OrderApiModel order) {
        return orderRepository.save(order);
    }

    @Override
    public OrderApiModel updateOrder(Long id, OrderApiModel order) {
        OrderApiModel existingOrder = getOrderById(id);
        existingOrder.setCustomerName(order.getCustomerName());
        existingOrder.setTotal(order.getTotal());
        return orderRepository.save(existingOrder);
    }

    @Override
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
