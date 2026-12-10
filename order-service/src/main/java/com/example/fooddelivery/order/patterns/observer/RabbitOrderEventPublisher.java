package com.example.fooddelivery.order.patterns.observer;

import com.example.fooddelivery.common.OrderEvent;
import com.example.fooddelivery.common.EventExchangeNames;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.AmqpException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class RabbitOrderEventPublisher implements OrderEventPublisher {
    public static final String EXCHANGE = EventExchangeNames.EXCHANGE;
    private static final Logger logger = LoggerFactory.getLogger(RabbitOrderEventPublisher.class);
    private final RabbitTemplate rabbitTemplate;

    public RabbitOrderEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publish(OrderEvent event) {
        try {
            rabbitTemplate.convertAndSend(EXCHANGE, event.type().name(), event);
        } catch (AmqpException exception) {
            logger.warn("RabbitMQ is unavailable. Event {} was not published.", event.type());
        }
    }
}
