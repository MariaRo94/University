package org.example.university.outbox;

import lombok.RequiredArgsConstructor;
import org.example.university.entity.OutboxEvent;
import org.example.university.repository.OutboxEventRepository;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OutboxService {

    private final OutboxEventRepository outboxEventRepository;
    private final ObjectMapper objectMapper;

    public void save(UUID eventId, String topic, String key, Object event) {
        outboxEventRepository.save(new OutboxEvent(eventId, topic, key, objectMapper.writeValueAsString(event)));
    }
}
