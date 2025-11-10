package com.eventshop.cart.cart_service.infrastructure.outbox;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "outbox_messages")
public class OutboxMessage {

    @Id
    @GeneratedValue
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "event_type", nullable = false)
    private String eventType;

    @Lob
    @Column(name = "payload_json", nullable = false)
    private String payloadJson;

    @Column(name = "occurred_at_utc", nullable = false)
    private Instant occurredAtUtc;

    @Column(name = "processed_at_utc")
    private Instant processedAtUtc;

    @Column(name = "retry_count", nullable = false)
    private int retryCount;

    protected OutboxMessage() {
    }

    public OutboxMessage(String eventType, String payloadJson, Instant occurredAtUtc) {
        this.eventType = eventType;
        this.payloadJson = payloadJson;
        this.occurredAtUtc = occurredAtUtc;
        this.retryCount = 0;
    }

    public UUID getId() {
        return id;
    }

    public String getEventType() {
        return eventType;
    }

    public String getPayloadJson() {
        return payloadJson;
    }

    public Instant getOccurredAtUtc() {
        return occurredAtUtc;
    }

    public Instant getProcessedAtUtc() {
        return processedAtUtc;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public void markProcessed(Instant processedAtUtc) {
        this.processedAtUtc = processedAtUtc;
    }

    public void incrementRetry() {
        this.retryCount++;
    }
}
