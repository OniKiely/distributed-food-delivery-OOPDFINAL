package com.example.fooddelivery.order.model;

import com.example.fooddelivery.common.OrderStatus;

public record OrderResponse(String orderId, OrderStatus status, double subtotal,
                            double deliveryFee, double total, String deliveryCondition) {
}
