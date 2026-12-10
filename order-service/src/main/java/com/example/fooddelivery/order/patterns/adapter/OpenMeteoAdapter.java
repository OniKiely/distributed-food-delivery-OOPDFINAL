package com.example.fooddelivery.order.patterns.adapter;

import org.springframework.web.client.RestClientException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OpenMeteoAdapter implements WeatherService {
    private static final Logger logger = LoggerFactory.getLogger(OpenMeteoAdapter.class);
    private final OpenMeteoClient client;

    public OpenMeteoAdapter(OpenMeteoClient client) {
        this.client = client;
    }

    @Override
    public WeatherCondition getWeather(String location) {
        try {
            ExternalWeatherResponse response = client.requestWeather(location);
            String condition = response.rainProbability() >= 50 ? "DELAYED" : "NORMAL";
            return new WeatherCondition(response.temperature(), response.rainProbability(), condition);
        } catch (RestClientException exception) {
            logger.warn("Weather API unavailable for {}. Using normal delivery conditions.", location);
            return new WeatherCondition(0.0, 0.0, "NORMAL");
        }
    }
}
