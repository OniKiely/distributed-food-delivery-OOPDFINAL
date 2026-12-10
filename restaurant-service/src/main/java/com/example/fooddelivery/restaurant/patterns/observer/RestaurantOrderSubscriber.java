package com.example.fooddelivery.restaurant.patterns.observer;

import com.example.fooddelivery.common.OrderEvent;
import com.example.fooddelivery.common.EventType;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RestaurantOrderSubscriber {
    @RabbitListener(queues = "restaurant.orders")
    public void handleEvent(OrderEvent event) {
        if (event.type() == EventType.ORDER_PLACED) {
            System.out.println("Restaurant received order: " + event.orderId());
        }
    }
}
