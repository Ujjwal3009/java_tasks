package com.epam.micro.visualizer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class VisualizerController {

    private static final Logger log = LoggerFactory.getLogger(VisualizerController.class);

    private final SavedMessageRepository repo;

    public VisualizerController(SavedMessageRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/saved-messages")
    public List<SavedMessage> getSavedMessages() {
        List<SavedMessage> list = repo.findAll();
        log.info("Fetched {} saved messages", list.size());
        return list;
    }
}
