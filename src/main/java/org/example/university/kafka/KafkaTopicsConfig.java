package org.example.university.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicsConfig {

    public static final String STUDENT_EVENTS_TOPIC = "university.students.events";

    @Bean
    public NewTopic studentEventsTopic() {
        return new NewTopic(STUDENT_EVENTS_TOPIC, 3, (short) 1);
    }
}
