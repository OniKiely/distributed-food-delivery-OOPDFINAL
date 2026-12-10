package com.example.fooddelivery.common;

public record OrderItemData(String menuItemId, String name, int quantity, double price) {
    public double totalPrice() {
        return quantity * price;
    }
}
