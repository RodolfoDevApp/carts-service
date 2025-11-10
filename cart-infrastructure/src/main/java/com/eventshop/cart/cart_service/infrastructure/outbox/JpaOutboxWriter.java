package com.eventshop.cart.cart_service.infrastructure.outbox;

import com.eventshop.cart.cart_service.application.outbox.OutboxWriter;
import com.eventshop.messaging.core.primitives.Event;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Component
public class JpaOutboxWriter implements OutboxWriter {

    private final OutboxMessageRepository outboxRepository;
    private final ObjectMapper objectMapper;

    public JpaOutboxWriter(OutboxMessageRepository outboxRepository,
                           ObjectMapper objectMapper) {
        this.outboxRepository = outboxRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    @Transactional
    public void enqueue(Event event) {
        String payload;
        try {
            payload = objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to serialize event for outbox: " + event.getClass().getName(), e);
        }

        OutboxMessage message = new OutboxMessage(
                event.getClass().getName(),
                payload,
                Instant.now()
        );

        outboxRepository.save(message);
    }
}
