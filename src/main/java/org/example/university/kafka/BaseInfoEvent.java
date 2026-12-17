package org.example.university.kafka;

import java.time.Instant;
import java.util.UUID;

public record BaseInfoEvent(
        UUID eventId,
        Long id,
        String name,
        Instant occurredAt
) {

    public static BaseInfoEvent of(Long id, String name) {
        return new BaseInfoEvent(UUID.randomUUID(), id, name, Instant.now());
    }
}
