package com.example.fooddelivery.order.patterns.state;

import com.example.fooddelivery.common.OrderStatus;
import com.example.fooddelivery.order.model.Order;

public class CreatedState implements OrderState {
    @Override public OrderStatus status() { return OrderStatus.CREATED; }
    @Override public void accept(Order order) { order.setState(new AcceptedState()); }
    @Override public void cancel(Order order) { order.setState(new CancelledState()); }
    @Override public void prepare(Order order) { throw invalid("prepare"); }
    @Override public void markReady(Order order) { throw invalid("mark ready"); }
    private IllegalStateException invalid(String action) { return new IllegalStateException("Cannot " + action + " a created order"); }
}
