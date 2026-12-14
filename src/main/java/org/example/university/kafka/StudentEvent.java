package org.example.university.kafka;

import java.time.Instant;

public record StudentEvent(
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
        return new StudentEvent(studentId, eventType, Instant.now());
    }
}
