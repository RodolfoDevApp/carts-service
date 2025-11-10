package com.eventshop.cart.cart_service.application.cart;

import java.util.Objects;
import java.util.UUID;

public class SetItemQuantityCommand {

    private final UUID userId;
    private final String sku;
    private final int quantity;

    public SetItemQuantityCommand(UUID userId, String sku, int quantity) {
        this.userId = Objects.requireNonNull(userId, "userId must not be null");
        this.sku = Objects.requireNonNull(sku, "sku must not be null");
        this.quantity = quantity;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getSku() {
        return sku;
    }

    public int getQuantity() {
        return quantity;
    }
}
