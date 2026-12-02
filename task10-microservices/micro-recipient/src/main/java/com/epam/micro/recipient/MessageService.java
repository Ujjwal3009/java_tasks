package com.epam.micro.recipient;

import io.micrometer.core.instrument.MeterRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class MessageService {

    private static final Logger log = LoggerFactory.getLogger(MessageService.class);
    private static final String QUEUE = "notification.queue";

    private final RabbitTemplate rabbitTemplate;
    private final List<String> list = Collections.synchronizedList(new ArrayList<>());
    private final AtomicInteger randomMetricValue = new AtomicInteger(0);
    private final Random random = new Random();

    public MessageService(RabbitTemplate rabbitTemplate, MeterRegistry meterRegistry) {
        this.rabbitTemplate = rabbitTemplate;
        meterRegistry.gauge("recipient_random_metric", randomMetricValue);
    }

    @Scheduled(fixedDelayString = "${scheduler.interval:5000}")
    public void pollFromRabbit() {
        // update custom metric with random value
        randomMetricValue.set(random.nextInt(100));

        Object obj = rabbitTemplate.receiveAndConvert(QUEUE);
        if (obj != null) {
            String msg = obj.toString();
            log.info("Received message from rabbit: {}", msg);
            System.out.println("Polled msg: " + msg);
            list.add(msg);
        } else {
            log.debug("No messages in queue right now");
        }
    }

    public List<String> getMessages() {
        List<String> res = new ArrayList<>();
        // read and remove one message per call
        synchronized (list) {
            if (!list.isEmpty()) {
                String msg = list.remove(0);
                res.add(msg);
            }
        }
        log.info("Returning {} message(s) to caller", res.size());
        return res;
    }
}
