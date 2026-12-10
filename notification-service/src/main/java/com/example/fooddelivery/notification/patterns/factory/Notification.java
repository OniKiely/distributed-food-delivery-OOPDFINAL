package com.example.fooddelivery.notification.patterns.factory;

public interface Notification {
    void send(String recipient, String message);
}
