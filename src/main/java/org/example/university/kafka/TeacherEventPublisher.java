package org.example.university.kafka;

import lombok.RequiredArgsConstructor;
import org.example.university.outbox.OutboxService;
import org.springframework.stereotype.Component;

import static org.example.university.kafka.KafkaTopicsConfig.TEACHER_EVENTS_TOPIC;

@Component
@RequiredArgsConstructor
public class TeacherEventPublisher {

    private final OutboxService outboxService;

    public void publish(TeacherEvent event) {
        outboxService.save(event.eventId(), TEACHER_EVENTS_TOPIC, String.valueOf(event.teacherId()), event);
    }
}
