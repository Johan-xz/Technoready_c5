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

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    
    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<List<OrderApiModel>> getAllOrders(){
        List<OrderApiModel> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderApiModel> getOrderById(@PathVariable Long id){
        OrderApiModel order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }


    @PostMapping
    public ResponseEntity<OrderApiModel> createOrder(@RequestBody OrderRequest orderRequest){
        OrderApiModel newOrder = new OrderApiModel();
        newOrder.setCustomerName(orderRequest.getCustomerName());
        newOrder.setTotal(orderRequest.getTotal());

        OrderApiModel createOrder = orderService.createOrder(newOrder);
        return new ResponseEntity<>(createOrder, HttpStatus.CREATED);  
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderApiModel> updateOrder(@PathVariable Long id, @RequestBody OrderRequest orderRequest){
        OrderApiModel updatedOrder = new OrderApiModel();
        updatedOrder.setCustomerName(orderRequest.getCustomerName());
        updatedOrder.setTotal(orderRequest.getTotal());

        OrderApiModel result = orderService.updateOrder(id, updatedOrder);
        return ResponseEntity.ok(result);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id){
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}
