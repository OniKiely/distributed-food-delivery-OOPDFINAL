package com.example.fooddelivery.order.patterns.state;

import com.example.fooddelivery.common.OrderStatus;
import com.example.fooddelivery.order.model.Order;

public interface OrderState {
    OrderStatus status();
    void accept(Order order);
    void cancel(Order order);
    void prepare(Order order);
    void markReady(Order order);
}
