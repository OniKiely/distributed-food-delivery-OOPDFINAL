package com.example.fooddelivery.order.patterns.observer;

import com.example.fooddelivery.common.OrderEvent;

public interface OrderEventPublisher {
    void publish(OrderEvent event);
}
