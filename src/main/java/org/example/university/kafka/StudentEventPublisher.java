package org.example.university.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import static org.example.university.kafka.KafkaTopicsConfig.STUDENT_EVENTS_TOPIC;

@Slf4j
@Component
@RequiredArgsConstructor
public class StudentEventPublisher {

    private final KafkaTemplate<String, StudentEvent> kafkaTemplate;

    public void publish(StudentEvent event) {
        var key = String.valueOf(event.studentId());
        kafkaTemplate.send(STUDENT_EVENTS_TOPIC, key, event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send {} event for student {}", event.eventType(), key, ex);
                    } else {
                        log.debug("Sent {} event for student {} to partition {} offset {}",
                                event.eventType(), key,
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
    }
}
