package com.eventshop.cart.cart_service.application.outbox;

import com.eventshop.messaging.core.primitives.Event;

public interface OutboxWriter {

    void enqueue(Event event);
}
