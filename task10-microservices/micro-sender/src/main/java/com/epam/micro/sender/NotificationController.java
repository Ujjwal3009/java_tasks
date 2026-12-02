package com.epam.micro.sender;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {

    private static final Logger log = LoggerFactory.getLogger(NotificationController.class);

    private final RabbitTemplate rabbitTemplate;

    public NotificationController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping("/notification")
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest req) {
        if (req == null || req.getMessage() == null || req.getMessage().isBlank()) {
            throw new RuntimeException("Message cannot be empty");
        }

        log.info("Sending notification from user={} msg={}", req.getUser(), req.getMessage());
        // send to rabbit
        rabbitTemplate.convertAndSend(RabbitConfig.QUEUE_NAME, req.getMessage());

        return ResponseEntity.ok("Sent");
    }
}
