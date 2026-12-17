package org.example.university.kafka;

import java.time.Instant;
import java.util.UUID;

public record StudentEvent(
        UUID eventId,
        Long studentId,
        EventType eventType,
        Instant occurredAt
) {

    public enum EventType {
        CREATED,
        UPDATED,
        DELETED
    }

    public static StudentEvent of(Long studentId, EventType eventType) {
        return new StudentEvent(UUID.randomUUID(), studentId, eventType, Instant.now());
    }
}
