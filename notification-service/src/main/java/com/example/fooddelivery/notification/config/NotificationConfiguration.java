package com.example.fooddelivery.notification.config;

import com.example.fooddelivery.notification.patterns.factory.NotificationFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationConfiguration {
    @Bean
    public NotificationFactory notificationFactory() {
        return new NotificationFactory();
    }
}
