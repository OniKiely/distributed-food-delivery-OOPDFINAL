package com.example.fooddelivery.order;

import com.example.fooddelivery.common.OrderItemData;
import com.example.fooddelivery.common.OrderStatus;
import com.example.fooddelivery.order.model.Order;
import com.example.fooddelivery.order.patterns.state.CreatedState;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderStateTest {
    @Test
    void createdOrderCanBeCancelled() {
        Order order = new Order("1", "Alex", "rest-001", "New York",
                List.of(new OrderItemData("1", "Burger", 1, 10)), 3.5, new CreatedState());

        order.cancel();

        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    void preparingOrderCannotBeCancelled() {
        Order order = new Order("1", "Alex", "rest-001", "New York",
                List.of(new OrderItemData("1", "Burger", 1, 10)), 3.5, new CreatedState());
        order.accept();
        order.prepare();

        assertThrows(IllegalStateException.class, order::cancel);
    }
}
