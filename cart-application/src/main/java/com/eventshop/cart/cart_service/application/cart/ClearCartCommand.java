package com.eventshop.cart.cart_service.application.cart;

import java.util.Objects;
import java.util.UUID;

public class ClearCartCommand {

    private final UUID userId;

    public ClearCartCommand(UUID userId) {
        this.userId = Objects.requireNonNull(userId, "userId must not be null");
    }

    public UUID getUserId() {
        return userId;
    }
}
