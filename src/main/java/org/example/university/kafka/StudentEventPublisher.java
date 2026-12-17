package org.example.university.kafka;

import lombok.RequiredArgsConstructor;
import org.example.university.outbox.OutboxService;
import org.springframework.stereotype.Component;

import static org.example.university.kafka.KafkaTopicsConfig.STUDENT_EVENTS_TOPIC;

@Component
@RequiredArgsConstructor
public class StudentEventPublisher {

    private final OutboxService outboxService;

    public void publish(StudentEvent event) {
        outboxService.save(event.eventId(), STUDENT_EVENTS_TOPIC, String.valueOf(event.studentId()), event);
    }
}
