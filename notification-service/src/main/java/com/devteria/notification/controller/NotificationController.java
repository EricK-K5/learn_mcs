package com.devteria.notification.controller;

import com.devteria.event.dto.NotificationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class NotificationController {
    @KafkaListener(topics = "notification-delivery")
    public void listenOnboardSuccessful(NotificationEvent message) {
        // Handle the received message
        log.info("Received message from Kafka topic : {}", message);
    }
}
