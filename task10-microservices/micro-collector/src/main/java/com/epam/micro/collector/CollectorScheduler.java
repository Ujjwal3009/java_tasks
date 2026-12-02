package com.epam.micro.collector;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class CollectorScheduler {

    private static final Logger log = LoggerFactory.getLogger(CollectorScheduler.class);

    private final RecipientClient recipientClient;
    private final SavedMessageRepository repo;

    public CollectorScheduler(RecipientClient recipientClient, SavedMessageRepository repo) {
        this.recipientClient = recipientClient;
        this.repo = repo;
    }

    @Scheduled(fixedDelayString = "${collector.interval:25000}")
    public void collectMessages() {
        log.info("Calling micro-recipient to collect messages");
        List<String> list = recipientClient.getMessages();

        if (list == null || list.isEmpty()) {
            log.info("Nothing received from micro-recipient");
            return;
        }

        // save each message to postgres
        for (int i = 0; i < list.size(); i++) {
            String msg = list.get(i);
            SavedMessage entity = new SavedMessage(msg, LocalDateTime.now());
            repo.save(entity);
            log.info("Saved message to db: {}", msg);
        }
    }
}
