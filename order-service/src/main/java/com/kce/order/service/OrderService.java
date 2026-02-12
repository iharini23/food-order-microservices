package com.kce.order.service;

import java.util.List;

import com.kce.order.entity.Order;

public interface OrderService {

    Order placeOrder(Order order);

    Order getOrderById(Long id);

    List<Order> getOrdersByUser(Long userId);

    Order updateOrderStatus(Long id, String status);

    Order cancelOrder(Long id);
}