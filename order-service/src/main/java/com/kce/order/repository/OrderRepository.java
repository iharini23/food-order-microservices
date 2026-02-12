package com.kce.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.kce.order.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}
