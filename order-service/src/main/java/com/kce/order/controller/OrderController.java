package com.kce.order.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.kce.order.entity.Order;
import com.kce.order.service.OrderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/orders")
@Tag(name = "Order Service", description = "Order CRUD Operations")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @Operation(
        summary = "Place new order",
        description = "Create a new food order"
    )
    public Order placeOrder(@RequestBody Order order) {
        return orderService.placeOrder(order);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Get order by ID",
        description = "Retrieve an order using its ID"
    )
    public Order getOrder(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping("/user/{userId}")
    @Operation(
        summary = "Get orders by User ID",
        description = "Retrieve all orders placed by a user"
    )
    public List<Order> getOrdersByUser(@PathVariable Long userId) {
        return orderService.getOrdersByUser(userId);
    }

    @PutMapping("/{id}/status")
    @Operation(
        summary = "Update order status",
        description = "Update the status of an order"
    )
    public Order updateOrderStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return orderService.updateOrderStatus(id, status);
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Cancel order",
        description = "Cancel an order using its ID"
    )
    public void cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
    }
}