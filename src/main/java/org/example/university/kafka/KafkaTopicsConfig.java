package org.example.university.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicsConfig {

    public static final String STUDENT_EVENTS_TOPIC = "university.students.events";
    public static final String TEACHER_EVENTS_TOPIC = "university.teachers.events";
    public static final String BASE_INFO_TOPIC = "university.base-info";

    @Bean
    public NewTopic studentEventsTopic() {
        return new NewTopic(STUDENT_EVENTS_TOPIC, 3, (short) 1);
    }

    @Bean
    public NewTopic teacherEventsTopic() {
        return new NewTopic(TEACHER_EVENTS_TOPIC, 3, (short) 1);
    }

    @Bean
    public NewTopic baseInfoTopic() {
        return new NewTopic(BASE_INFO_TOPIC, 3, (short) 1);
    }
}
