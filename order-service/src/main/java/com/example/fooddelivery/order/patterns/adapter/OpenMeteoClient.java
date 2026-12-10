package com.example.fooddelivery.order.patterns.adapter;

import org.springframework.web.client.RestClient;

import java.util.Map;

public class OpenMeteoClient {
    private final RestClient client;

    public OpenMeteoClient() {
        this.client = RestClient.builder()
                .baseUrl("https://api.open-meteo.com/v1/forecast")
                .build();
    }

    public ExternalWeatherResponse requestWeather(String location) {
        // A real deployment would geocode the location first.
        Map<?, ?> response = client.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("latitude", 40.7128)
                        .queryParam("longitude", -74.0060)
                        .queryParam("current", "temperature_2m,precipitation")
                        .build())
                .retrieve()
                .body(Map.class);

        Object currentValue = response == null ? null : response.get("current");
        Map<?, ?> current = currentValue instanceof Map<?, ?> map ? map : Map.of();
        double temperature = number(current.get("temperature_2m"));
        double precipitation = number(current.get("precipitation"));
        return new ExternalWeatherResponse(temperature, precipitation > 0 ? 80 : 10);
    }

    private double number(Object value) {
        return value instanceof Number number ? number.doubleValue() : 0.0;
    }
}
