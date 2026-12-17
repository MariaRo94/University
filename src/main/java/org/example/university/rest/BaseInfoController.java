package org.example.university.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.university.kafka.BaseInfoEvent;
import org.example.university.kafka.BaseInfoEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Базовая информация", description = "Публикация базовой информации в Kafka")
@Slf4j
@RestController
@RequestMapping("/base-info")
@RequiredArgsConstructor
public class BaseInfoController {

    private final BaseInfoEventPublisher baseInfoEventPublisher;

    @Operation(summary = "Опубликовать базовую информацию", description = "Отправляет событие в топик university.base-info")
    @PostMapping
    public ResponseEntity<Void> publish(@Valid @RequestBody BaseInfoRequest request) {
        log.debug("POST /base-info id={}", request.id());
        baseInfoEventPublisher.publish(BaseInfoEvent.of(request.id(), request.name()));
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
}
