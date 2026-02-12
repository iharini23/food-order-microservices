package com.kce.order.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kce.order.entity.Order;
import com.kce.order.entity.OrderItem;
import com.kce.order.repository.OrderRepository;
import com.kce.order.service.OrderService;
import com.kce.order.utils.OrderItemNotFoundException;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // PLACE ORDER
    @Override
    public Order placeOrder(Order order) {

        double totalAmount = 0.0;

        if (order.getItems() != null) {
            for (OrderItem item : order.getItems()) {
                totalAmount += item.getPrice() * item.getQuantity();
            }
        }

        order.setTotalAmount(totalAmount);
        order.setOrderTime(LocalDateTime.now());
        order.setStatus("PLACED");

        return orderRepository.save(order);
    }

    // GET ORDER BY ID  ✅ FIXED
    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderItemNotFoundException(id));
    }

    // GET ORDERS BY USER ID
    @Override
    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    // UPDATE ORDER STATUS
    @Override
    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    // CANCEL ORDER
    @Override
    public Order cancelOrder(Long id) {
        Order order = getOrderById(id);

        if ("PREPARING".equals(order.getStatus()) ||
            "READY".equals(order.getStatus())) {
            throw new RuntimeException("Order cannot be cancelled at this stage");
        }

        order.setStatus("CANCELLED");
        return orderRepository.save(order);
    }
}