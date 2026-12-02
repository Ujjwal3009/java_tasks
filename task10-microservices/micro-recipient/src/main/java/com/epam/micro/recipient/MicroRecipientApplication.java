package com.epam.micro.recipient;

import org.springframework.amqp.core.Queue;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MicroRecipientApplication {

    public static void main(String[] args) {
        SpringApplication.run(MicroRecipientApplication.class, args);
    }

    @Bean
    public Queue notificationQueue() {
        return new Queue("notification.queue", true);
    }
}
