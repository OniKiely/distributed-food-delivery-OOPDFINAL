package com.example.fooddelivery.order.patterns.state;

import com.example.fooddelivery.common.OrderStatus;
import com.example.fooddelivery.order.model.Order;

public class AcceptedState implements OrderState {
    @Override public OrderStatus status() { return OrderStatus.ACCEPTED; }
    @Override public void accept(Order order) { throw invalid("accept"); }
    @Override public void cancel(Order order) { order.setState(new CancelledState()); }
    @Override public void prepare(Order order) { order.setState(new PreparingState()); }
    @Override public void markReady(Order order) { throw invalid("mark ready"); }
    private IllegalStateException invalid(String action) { return new IllegalStateException("Cannot " + action + " an accepted order"); }
}
