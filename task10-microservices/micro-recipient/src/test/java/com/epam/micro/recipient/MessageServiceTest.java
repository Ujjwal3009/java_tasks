package com.epam.micro.recipient;

import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MessageServiceTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    private MessageService service;

    @BeforeEach
    void setUp() {
        service = new MessageService(rabbitTemplate, new SimpleMeterRegistry());
    }

    @Test
    void testPollAndGetOneMessagePerCall() {
        when(rabbitTemplate.receiveAndConvert("notification.queue"))
                .thenReturn("first msg")
                .thenReturn("second msg");

        service.pollFromRabbit();
        service.pollFromRabbit();

        List<String> firstCall = service.getMessages();
        assertEquals(1, firstCall.size());
        assertEquals("first msg", firstCall.get(0));

        List<String> secondCall = service.getMessages();
        assertEquals(1, secondCall.size());
        assertEquals("second msg", secondCall.get(0));

        List<String> emptyCall = service.getMessages();
        assertTrue(emptyCall.isEmpty());
    }

    @Test
    void testPollNullDoesNotAdd() {
        when(rabbitTemplate.receiveAndConvert("notification.queue")).thenReturn(null);

        service.pollFromRabbit();

        List<String> res = service.getMessages();
        assertTrue(res.isEmpty());
    }
}
