package com.example.fooddelivery.notification;

import com.example.fooddelivery.notification.patterns.factory.EmailNotification;
import com.example.fooddelivery.notification.patterns.factory.NotificationFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationFactoryTest {
    @Test
    void createsEmailNotification() {
        assertInstanceOf(EmailNotification.class, new NotificationFactory().create("email"));
    }

    @Test
    void rejectsUnknownNotificationType() {
        assertThrows(IllegalArgumentException.class,
                () -> new NotificationFactory().create("carrier-pigeon"));
    }
}
