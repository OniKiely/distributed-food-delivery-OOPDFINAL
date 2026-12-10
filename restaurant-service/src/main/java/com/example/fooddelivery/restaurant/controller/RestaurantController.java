package com.example.fooddelivery.restaurant.controller;

import com.example.fooddelivery.restaurant.model.MenuItem;
import com.example.fooddelivery.restaurant.model.Restaurant;
import com.example.fooddelivery.restaurant.service.RestaurantService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {
    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping
    public List<Restaurant> getRestaurants() {
        return restaurantService.findAll();
    }

    @GetMapping("/{restaurantId}/menu")
    public List<MenuItem> getMenu(@PathVariable("restaurantId") String restaurantId) {
        return restaurantService.menuFor(restaurantId);
    }

    @ExceptionHandler(com.example.fooddelivery.restaurant.service.RestaurantNotFoundException.class)
    public ResponseEntity<String> restaurantNotFound(
            com.example.fooddelivery.restaurant.service.RestaurantNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
    }
}
