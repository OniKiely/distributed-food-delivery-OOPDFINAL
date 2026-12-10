package com.example.fooddelivery.notification.patterns.observer;

import com.example.fooddelivery.common.EventExchangeNames;
import com.example.fooddelivery.common.OrderEvent;
import com.example.fooddelivery.notification.service.NotificationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationSubscriber {
    private final NotificationService notificationService;

    public NotificationSubscriber(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @RabbitListener(queues = "customer.notifications")
    public void handleEvent(OrderEvent event) {
        notificationService.notifyCustomer(event);
    }
}
