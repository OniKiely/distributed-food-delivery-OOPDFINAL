package com.example.fooddelivery.order.model;

import com.example.fooddelivery.common.OrderItemData;
import com.example.fooddelivery.common.OrderStatus;
import com.example.fooddelivery.order.patterns.state.OrderState;

import java.util.List;

public class Order {
    private final String id;
    private final String customerName;
    private final String restaurantId;
    private final String deliveryLocation;
    private final List<OrderItemData> items;
    private final double deliveryFee;
    private OrderState state;

    public Order(String id, String customerName, String restaurantId,
                 String deliveryLocation, List<OrderItemData> items,
                 double deliveryFee, OrderState initialState) {
        this.id = id;
        this.customerName = customerName;
        this.restaurantId = restaurantId;
        this.deliveryLocation = deliveryLocation;
        this.items = List.copyOf(items);
        this.deliveryFee = deliveryFee;
        this.state = initialState;
    }

    public double subtotal() {
        return items.stream().mapToDouble(OrderItemData::totalPrice).sum();
    }

    public double total() {
        return subtotal() + deliveryFee;
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void accept() { state.accept(this); }
    public void cancel() { state.cancel(this); }
    public void prepare() { state.prepare(this); }
    public void markReady() { state.markReady(this); }

    public String getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getRestaurantId() { return restaurantId; }
    public String getDeliveryLocation() { return deliveryLocation; }
    public List<OrderItemData> getItems() { return items; }
    public double getDeliveryFee() { return deliveryFee; }
    public OrderStatus getStatus() { return state.status(); }
}
