package org.example.university.kafka;

import lombok.RequiredArgsConstructor;
import org.example.university.outbox.OutboxService;
import org.springframework.stereotype.Component;

import static org.example.university.kafka.KafkaTopicsConfig.BASE_INFO_TOPIC;

@Component
@RequiredArgsConstructor
public class BaseInfoEventPublisher {

    private final OutboxService outboxService;

    public void publish(BaseInfoEvent event) {
        outboxService.save(event.eventId(), BASE_INFO_TOPIC, String.valueOf(event.id()), event);
    }
}
