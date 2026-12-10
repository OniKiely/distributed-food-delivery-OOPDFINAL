package com.example.fooddelivery.order.patterns.strategy;

import com.example.fooddelivery.order.model.OrderRequest;

public class StandardFeeStrategy implements DeliveryFeeStrategy {
    @Override
    public double calculate(OrderRequest request) {
        return 3.50;
    }
}
