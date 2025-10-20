package com.johan.OrderAPI.service;

import java.util.List;

import com.johan.OrderAPI.model.OrderApiModel;

public interface OrderService {
    List<OrderApiModel> getAllOrders();
    OrderApiModel getOrderById(Long id);
    OrderApiModel createOrder(OrderApiModel order);
    OrderApiModel updateOrder(Long id, OrderApiModel order);
    void deleteOrder(Long id);
    
}