package com.example.fooddelivery.order.patterns.command;

import com.example.fooddelivery.order.model.Order;
import com.example.fooddelivery.order.model.OrderRequest;
import com.example.fooddelivery.order.service.OrderService;

public class PlaceOrderCommand implements OrderCommand {
    private final OrderService orderService;
    private final OrderRequest request;
    private Order result;

    public PlaceOrderCommand(OrderService orderService, OrderRequest request) {
        this.orderService = orderService;
        this.request = request;
    }

    @Override
    public void execute() {
        result = orderService.placeOrder(request);
    }

    public Order result() { return result; }
}
