package com.kce.order.utils;

public class OrderItemNotFoundException extends RuntimeException {

    public OrderItemNotFoundException(Long id) {
        super("Order not found with id : " + id);
    }
}