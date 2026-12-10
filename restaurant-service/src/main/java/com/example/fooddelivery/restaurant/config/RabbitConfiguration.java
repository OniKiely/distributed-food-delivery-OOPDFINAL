package com.example.fooddelivery.restaurant.config;

import com.example.fooddelivery.common.EventExchangeNames;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfiguration {
    @Bean public TopicExchange orderEventsExchange() { return new TopicExchange(EventExchangeNames.EXCHANGE); }
    @Bean public Queue restaurantOrdersQueue() { return new Queue("restaurant.orders"); }
    @Bean public Binding restaurantBinding(Queue restaurantOrdersQueue, TopicExchange orderEventsExchange) {
        return BindingBuilder.bind(restaurantOrdersQueue).to(orderEventsExchange).with("ORDER_PLACED");
    }

    @Bean
    public MessageConverter rabbitMessageConverter(ObjectMapper objectMapper) {
        return new Jackson2JsonMessageConverter(objectMapper);
    }
}
