package com.example.fooddelivery.order.patterns.state;

import com.example.fooddelivery.common.OrderStatus;
import com.example.fooddelivery.order.model.Order;

public class CancelledState implements OrderState {
    @Override public OrderStatus status() { return OrderStatus.CANCELLED; }
    @Override public void accept(Order order) { throw invalid("accept"); }
    @Override public void cancel(Order order) { throw invalid("cancel"); }
    @Override public void prepare(Order order) { throw invalid("prepare"); }
    @Override public void markReady(Order order) { throw invalid("mark ready"); }
    private IllegalStateException invalid(String action) { return new IllegalStateException("Cannot " + action + " a cancelled order"); }
}
