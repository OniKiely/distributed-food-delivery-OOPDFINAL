package com.example.fooddelivery.restaurant;

import com.example.fooddelivery.restaurant.service.RestaurantService;
import com.example.fooddelivery.restaurant.service.RestaurantNotFoundException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RestaurantServiceTest {
    private final RestaurantService service = new RestaurantService();

    @Test
    void returnsSeededRestaurants() {
        assertEquals(2, service.findAll().size());
    }

    @Test
    void returnsMenuForRestaurant() {
        assertEquals(2, service.menuFor("rest-001").size());
    }

    @Test
    void acceptsWhitespaceAndDifferentCasingInRestaurantId() {
        assertEquals(2, service.menuFor(" REST-001 ").size());
    }

    @Test
    void rejectsUnknownRestaurantWithClearException() {
        assertThrows(RestaurantNotFoundException.class, () -> service.menuFor("missing"));
    }
}
