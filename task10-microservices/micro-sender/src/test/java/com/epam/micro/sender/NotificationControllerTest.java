package com.epam.micro.sender;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class NotificationControllerTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private NotificationController controller;

    @Test
    void testSendNotification() {
        NotificationRequest dto = new NotificationRequest("alex", "hello there");

        ResponseEntity<String> res = controller.sendNotification(dto);

        assertEquals(200, res.getStatusCode().value());
        assertEquals("Sent", res.getBody());
        verify(rabbitTemplate).convertAndSend("notification.queue", "hello there");
    }

    @Test
    void testEmptyMessageThrows() {
        NotificationRequest dto = new NotificationRequest("alex", "");
        assertThrows(RuntimeException.class, () -> controller.sendNotification(dto));
    }
}
