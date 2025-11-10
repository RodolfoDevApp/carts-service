package com.eventshop.cart.cart_service.application.cart;

import java.util.Objects;
import java.util.UUID;

public class RemoveItemFromCartCommand {

    private final UUID userId;
    private final String sku;

    public RemoveItemFromCartCommand(UUID userId, String sku) {
        this.userId = Objects.requireNonNull(userId, "userId must not be null");
        this.sku = Objects.requireNonNull(sku, "sku must not be null");
    }

    public UUID getUserId() {
        return userId;
    }

    public String getSku() {
        return sku;
    }
}
