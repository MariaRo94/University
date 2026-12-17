package org.example.university.kafka;

import java.time.Instant;
import java.util.UUID;

public record TeacherEvent(
        UUID eventId,
        Long teacherId,
        EventType eventType,
        Instant occurredAt
) {

    public enum EventType {
        CREATED,
        DELETED
    }

    public static TeacherEvent of(Long teacherId, EventType eventType) {
        return new TeacherEvent(UUID.randomUUID(), teacherId, eventType, Instant.now());
    }
}
