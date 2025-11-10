package com.eventshop.cart.cart_service.infrastructure.outbox;

import com.eventshop.messaging.core.abstractions.EventBus;
import com.eventshop.messaging.core.primitives.Event;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
public class OutboxDispatcher {

    private static final Logger log = LoggerFactory.getLogger(OutboxDispatcher.class);

    private final OutboxMessageRepository outboxRepository;
    private final EventBus eventBus;
    private final ObjectMapper objectMapper;
    private final OutboxDispatcherProperties properties;

    public OutboxDispatcher(OutboxMessageRepository outboxRepository,
                            EventBus eventBus,
                            ObjectMapper objectMapper,
                            OutboxDispatcherProperties properties) {
        this.outboxRepository = outboxRepository;
        this.eventBus = eventBus;
        this.objectMapper = objectMapper;
        this.properties = properties;
    }

    @Transactional
    public int dispatchPendingMessages() {
        List<OutboxMessage> messages =
                outboxRepository.findTop100ByProcessedAtUtcIsNullAndRetryCountLessThanOrderByOccurredAtUtcAsc(
                        properties.getMaxRetryCount()
                );

        if (messages.isEmpty()) {
            return 0;
        }

        int processed = 0;

        for (OutboxMessage message : messages) {
            try {
                Class<?> type = Class.forName(message.getEventType());
                Event event = (Event) objectMapper.readValue(message.getPayloadJson(), type);

                // IMPORTANTE: usar publishAsync, no publish
                eventBus.publishAsync(event).get(5, TimeUnit.SECONDS);

                message.markProcessed(Instant.now());
                processed++;
            } catch (Exception ex) {
                log.error("Failed to dispatch outbox message {}", message.getId(), ex);
                message.incrementRetry();
            }
        }

        return processed;
    }
}
