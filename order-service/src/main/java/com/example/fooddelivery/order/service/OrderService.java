package com.example.fooddelivery.order.service;

import com.example.fooddelivery.common.EventType;
import com.example.fooddelivery.common.OrderEvent;
import com.example.fooddelivery.common.OrderStatus;
import com.example.fooddelivery.order.model.Order;
import com.example.fooddelivery.order.model.OrderRequest;
import com.example.fooddelivery.order.model.OrderResponse;
import com.example.fooddelivery.order.patterns.adapter.WeatherCondition;
import com.example.fooddelivery.order.patterns.adapter.WeatherService;
import com.example.fooddelivery.order.patterns.observer.OrderEventPublisher;
import com.example.fooddelivery.order.patterns.repository.OrderRepository;
import com.example.fooddelivery.order.patterns.state.CreatedState;
import com.example.fooddelivery.order.patterns.strategy.DeliveryFeeCalculator;

import java.time.Instant;
import java.util.UUID;

public class OrderService {
    private final OrderRepository repository;
    private final DeliveryFeeCalculator feeCalculator;
    private final WeatherService weatherService;
    private final OrderEventPublisher eventPublisher;

    public OrderService(OrderRepository repository, DeliveryFeeCalculator feeCalculator,
                        WeatherService weatherService, OrderEventPublisher eventPublisher) {
        this.repository = repository;
        this.feeCalculator = feeCalculator;
        this.weatherService = weatherService;
        this.eventPublisher = eventPublisher;
    }

    public Order placeOrder(OrderRequest request) {
        validate(request);
        String id = UUID.randomUUID().toString();
        double fee = feeCalculator.calculate(request);
        Order order = new Order(id, request.customerName(), request.restaurantId(),
                request.deliveryLocation(), request.items(), fee, new CreatedState());
        repository.save(order);
        publish(EventType.ORDER_PLACED, order);
        return order;
    }

    public Order getOrder(String orderId) {
        return repository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
    }

    public void acceptOrder(String orderId) {
        Order order = getOrder(orderId);
        order.accept();
        repository.save(order);
        publish(EventType.ORDER_ACCEPTED, order);
    }

    public void cancelOrder(String orderId) {
        Order order = getOrder(orderId);
        order.cancel();
        repository.save(order);
        publish(EventType.ORDER_CANCELLED, order);
    }

    public void prepareOrder(String orderId) {
        Order order = getOrder(orderId);
        order.prepare();
        repository.save(order);
    }

    public void markOrderReady(String orderId) {
        Order order = getOrder(orderId);
        order.markReady();
        repository.save(order);
        publish(EventType.ORDER_READY, order);
    }

    public OrderResponse toResponse(Order order) {
        WeatherCondition weather = weatherService.getWeather(order.getDeliveryLocation());
        return new OrderResponse(order.getId(), order.getStatus(), order.subtotal(),
                order.getDeliveryFee(), order.total(), weather.deliveryCondition());
    }

    private void publish(EventType type, Order order) {
        eventPublisher.publish(new OrderEvent(type, order.getId(), order.getRestaurantId(), Instant.now()));
    }

    private void validate(OrderRequest request) {
        if (request == null || request.items() == null || request.items().isEmpty()) {
            throw new IllegalArgumentException("An order must contain at least one item");
        }
        if (request.customerName() == null || request.customerName().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }
    }
}
