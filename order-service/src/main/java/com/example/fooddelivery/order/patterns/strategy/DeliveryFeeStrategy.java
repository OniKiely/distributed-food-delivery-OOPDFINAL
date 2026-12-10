package com.example.fooddelivery.order.patterns.strategy;

import com.example.fooddelivery.order.model.OrderRequest;

public interface DeliveryFeeStrategy {
    double calculate(OrderRequest request);
}
