package com.example.fooddelivery.order.config;

import com.example.fooddelivery.order.patterns.adapter.OpenMeteoAdapter;
import com.example.fooddelivery.order.patterns.adapter.OpenMeteoClient;
import com.example.fooddelivery.order.patterns.adapter.WeatherService;
import com.example.fooddelivery.order.patterns.repository.InMemoryOrderRepository;
import com.example.fooddelivery.order.patterns.repository.OrderRepository;
import com.example.fooddelivery.order.patterns.strategy.DeliveryFeeCalculator;
import com.example.fooddelivery.order.patterns.strategy.StandardFeeStrategy;
import com.example.fooddelivery.order.service.OrderService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderServiceConfiguration {
    @Bean
    public OrderRepository orderRepository() { return new InMemoryOrderRepository(); }

    @Bean
    public DeliveryFeeCalculator deliveryFeeCalculator() {
        return new DeliveryFeeCalculator(new StandardFeeStrategy());
    }

    @Bean
    public WeatherService weatherService() {
        return new OpenMeteoAdapter(new OpenMeteoClient());
    }

    @Bean
    public OrderService orderService(OrderRepository repository,
                                     DeliveryFeeCalculator calculator,
                                     WeatherService weatherService,
                                     com.example.fooddelivery.order.patterns.observer.OrderEventPublisher publisher) {
        return new OrderService(repository, calculator, weatherService, publisher);
    }
}
