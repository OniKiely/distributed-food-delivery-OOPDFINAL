package com.example.fooddelivery.notification.patterns.factory;

public class NotificationFactory {
    public Notification create(String type) {
        return switch (type.toLowerCase()) {
            case "email" -> new EmailNotification();
            case "sms" -> new SmsNotification();
            case "push" -> new PushNotification();
            default -> throw new IllegalArgumentException("Unsupported notification type: " + type);
        };
    }
}
