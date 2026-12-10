package com.example.fooddelivery.order.patterns.observer;

import com.example.fooddelivery.common.OrderEvent;

import java.util.ArrayList;
import java.util.List;

public class InMemoryOrderEventPublisher implements OrderEventPublisher {
    private final List<OrderEvent> events = new ArrayList<>();

    @Override
    public void publish(OrderEvent event) {
        events.add(event);
    }

    public List<OrderEvent> events() {
        return List.copyOf(events);
    }
}
