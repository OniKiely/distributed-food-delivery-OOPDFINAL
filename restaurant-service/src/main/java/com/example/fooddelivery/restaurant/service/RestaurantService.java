package com.example.fooddelivery.restaurant.service;

import com.example.fooddelivery.restaurant.model.MenuItem;
import com.example.fooddelivery.restaurant.model.Restaurant;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {
    private final List<Restaurant> restaurants = List.of(
            new Restaurant("rest-001", "The Friendly Fork", "1 Main Street", List.of(
                    new MenuItem("item-001", "Classic Burger", 12.00),
                    new MenuItem("item-002", "Fries", 4.00))),
            new Restaurant("rest-002", "Green Bowl", "2 Main Street", List.of(
                    new MenuItem("item-003", "Vegetable Bowl", 11.00),
                    new MenuItem("item-004", "Fruit Smoothie", 5.00)))
    );

    public List<Restaurant> findAll() {
        return restaurants;
    }

    public Restaurant findById(String id) {
        String requestedId = id == null ? "" : id.trim();
        return restaurants.stream()
                .filter(restaurant -> restaurant.id().equalsIgnoreCase(requestedId))
                .findFirst()
                .orElseThrow(() -> new RestaurantNotFoundException(requestedId));
    }

    public List<MenuItem> menuFor(String restaurantId) {
        return findById(restaurantId).menu();
    }
}
