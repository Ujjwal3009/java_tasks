package com.epam.micro.collector;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "micro-recipient", url = "${recipient.url}")
public interface RecipientClient {

    @GetMapping("/message")
    List<String> getMessages();
}
