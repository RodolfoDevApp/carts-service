package com.eventshop.cart.cart_service.application.cart;

import java.util.Objects;
import java.util.UUID;

public class CheckoutCartCommand {

    private final UUID userId;

    public CheckoutCartCommand(UUID userId) {
        this.userId = Objects.requireNonNull(userId, "userId must not be null");
    }

    public UUID getUserId() {
        return userId;
    }
}
