package com.example.fooddelivery.order.patterns.strategy;

import com.example.fooddelivery.order.model.OrderRequest;

public class DeliveryFeeCalculator {
    private DeliveryFeeStrategy strategy;

    public DeliveryFeeCalculator(DeliveryFeeStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(DeliveryFeeStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(OrderRequest request) {
        return strategy.calculate(request);
    }
}
