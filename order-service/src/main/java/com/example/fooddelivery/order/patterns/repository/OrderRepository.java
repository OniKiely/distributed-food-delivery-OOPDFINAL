package com.example.fooddelivery.order.patterns.repository;

import com.example.fooddelivery.order.model.Order;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(String orderId);
    void deleteById(String orderId);
}
