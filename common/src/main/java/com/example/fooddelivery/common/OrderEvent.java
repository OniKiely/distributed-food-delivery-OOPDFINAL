package com.example.fooddelivery.common;

import java.time.Instant;

public record OrderEvent(EventType type, String orderId, String restaurantId, Instant occurredAt) {
}
