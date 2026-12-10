package com.example.fooddelivery.order;

import com.example.fooddelivery.common.OrderItemData;
import com.example.fooddelivery.common.OrderStatus;
import com.example.fooddelivery.order.model.Order;
import com.example.fooddelivery.order.model.OrderRequest;
import com.example.fooddelivery.order.patterns.adapter.WeatherCondition;
import com.example.fooddelivery.order.patterns.adapter.WeatherService;
import com.example.fooddelivery.order.patterns.observer.InMemoryOrderEventPublisher;
import com.example.fooddelivery.order.patterns.repository.InMemoryOrderRepository;
import com.example.fooddelivery.order.patterns.strategy.DeliveryFeeCalculator;
import com.example.fooddelivery.order.patterns.strategy.ExpressFeeStrategy;
import com.example.fooddelivery.order.service.OrderService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {
    private final InMemoryOrderEventPublisher publisher = new InMemoryOrderEventPublisher();
    private final WeatherService weather = location -> new WeatherCondition(20, 10, "NORMAL");
    private final OrderService service = new OrderService(
            new InMemoryOrderRepository(),
            new DeliveryFeeCalculator(new ExpressFeeStrategy()),
            weather,
            publisher);

    @Test
    void placingAnOrderCalculatesTotalAndPublishesEvent() {
        Order order = service.placeOrder(request());

        assertEquals(OrderStatus.CREATED, order.getStatus());
        assertEquals(20.00, order.subtotal());
        assertEquals(27.00, order.total());
        assertEquals(1, publisher.events().size());
    }

    @Test
    void acceptedOrderCanBePreparedAndMarkedReady() {
        Order order = service.placeOrder(request());

        service.acceptOrder(order.getId());
        service.prepareOrder(order.getId());
        service.markOrderReady(order.getId());

        assertEquals(OrderStatus.READY, service.getOrder(order.getId()).getStatus());
    }

    @Test
    void invalidOrderRequestIsRejected() {
        OrderRequest invalid = new OrderRequest("Alex", "rest-001", List.of(), "STANDARD", "New York");

        assertThrows(IllegalArgumentException.class, () -> service.placeOrder(invalid));
    }

    private OrderRequest request() {
        return new OrderRequest("Alex", "rest-001",
                List.of(new OrderItemData("item-1", "Burger", 2, 10.00)),
                "EXPRESS", "New York");
    }
}
