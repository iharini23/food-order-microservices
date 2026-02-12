package com.kce.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.kce.order.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
