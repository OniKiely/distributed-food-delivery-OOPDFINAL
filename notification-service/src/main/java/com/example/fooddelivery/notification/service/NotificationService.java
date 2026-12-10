package com.example.fooddelivery.notification.service;

import com.example.fooddelivery.common.OrderEvent;
import com.example.fooddelivery.notification.patterns.factory.NotificationFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final NotificationFactory factory;

    public NotificationService(NotificationFactory factory) {
        this.factory = factory;
    }

    public void notifyCustomer(OrderEvent event) {
        String message = "Order " + event.orderId() + " changed: " + event.type();
        factory.create("push").send("customer", message);
    }
}
