package com.example.fooddelivery.order.model;

import com.example.fooddelivery.common.OrderItemData;
import java.util.List;

public record OrderRequest(String customerName, String restaurantId,
                           List<OrderItemData> items, String deliveryType,
                           String deliveryLocation) {
}
