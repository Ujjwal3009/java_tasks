package com.epam.micro.collector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CollectorSchedulerTest {

    @Mock
    private RecipientClient recipientClient;

    @Mock
    private SavedMessageRepository repo;

    @InjectMocks
    private CollectorScheduler scheduler;

    @Test
    void testCollectAndSave() {
        when(recipientClient.getMessages()).thenReturn(List.of("msg1", "msg2"));

        scheduler.collectMessages();

        verify(repo, times(2)).save(any(SavedMessage.class));
    }

    @Test
    void testCollectEmptyList() {
        when(recipientClient.getMessages()).thenReturn(Collections.emptyList());

        scheduler.collectMessages();

        verify(repo, never()).save(any());
    }
}
