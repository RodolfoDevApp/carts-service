package com.eventshop.cart.cart_service.infrastructure.outbox;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OutboxDispatcherScheduler {

    private static final Logger log = LoggerFactory.getLogger(OutboxDispatcherScheduler.class);

    private final OutboxDispatcher dispatcher;

    public OutboxDispatcherScheduler(OutboxDispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    @Scheduled(fixedDelayString = "${outbox.dispatcher.delay-ms:5000}")
    public void run() {
        try {
            int processed = dispatcher.dispatchPendingMessages();
            if (processed > 0) {
                log.info("Outbox dispatched {} messages from cart-service", processed);
            }
        } catch (Exception ex) {
            log.error("Error dispatching outbox messages from cart-service", ex);
        }
    }
}
