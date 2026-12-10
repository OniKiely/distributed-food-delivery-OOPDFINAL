package com.example.fooddelivery.order.patterns.command;

import com.example.fooddelivery.order.service.OrderService;

public class AcceptOrderCommand implements OrderCommand {
    private final OrderService orderService;
    private final String orderId;

    public AcceptOrderCommand(OrderService orderService, String orderId) {
        this.orderService = orderService;
        this.orderId = orderId;
    }

    @Override
    public void execute() {
        orderService.acceptOrder(orderId);
    }
}
