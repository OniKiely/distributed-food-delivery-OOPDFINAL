package com.example.fooddelivery.restaurant.model;

import java.util.List;

public record Restaurant(String id, String name, String address, List<MenuItem> menu) {
    public Restaurant {
        menu = List.copyOf(menu);
    }
}
