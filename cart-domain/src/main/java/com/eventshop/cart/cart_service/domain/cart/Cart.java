package com.eventshop.cart.cart_service.domain.cart;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class Cart {

    private final UUID id;
    private final UUID userId;
    private CartStatus status;
    private final List<CartItem> items;
    private final Instant createdAt;
    private Instant updatedAt;

    private Cart(UUID id, UUID userId, CartStatus status,
                 List<CartItem> items,
                 Instant createdAt,
                 Instant updatedAt) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.userId = Objects.requireNonNull(userId, "userId must not be null");
        this.status = Objects.requireNonNull(status, "status must not be null");
        this.items = new ArrayList<>(Objects.requireNonNull(items, "items must not be null"));
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt must not be null");
    }

    public static Cart createNew(UUID userId) {
        Instant now = Instant.now();
        return new Cart(
                UUID.randomUUID(),
                userId,
                CartStatus.ACTIVE,
                new ArrayList<>(),
                now,
                now
        );
    }

    public static Cart reconstruct(UUID id,
                                   UUID userId,
                                   CartStatus status,
                                   List<CartItem> items,
                                   Instant createdAt,
                                   Instant updatedAt) {
        return new Cart(id, userId, status, items, createdAt, updatedAt);
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public CartStatus getStatus() {
        return status;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    private void touch() {
        this.updatedAt = Instant.now();
    }

    private void ensureActive() {
        if (status != CartStatus.ACTIVE) {
            throw new IllegalStateException("Cart is not ACTIVE");
        }
    }

    public void addItem(String sku, int quantity) {
        ensureActive();
        Optional<CartItem> existing = items.stream()
                .filter(i -> i.getSku().equals(sku))
                .findFirst();

        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            items.add(new CartItem(sku, quantity));
        }
        touch();
    }

    public void setItemQuantity(String sku, int quantity) {
        ensureActive();
        if (quantity <= 0) {
            removeItem(sku);
            return;
        }

        Optional<CartItem> existing = items.stream()
                .filter(i -> i.getSku().equals(sku))
                .findFirst();

        if (existing.isPresent()) {
            existing.get().setQuantity(quantity);
        } else {
            items.add(new CartItem(sku, quantity));
        }
        touch();
    }

    public void removeItem(String sku) {
        ensureActive();
        items.removeIf(i -> i.getSku().equals(sku));
        touch();
    }

    public void clear() {
        ensureActive();
        items.clear();
        touch();
    }

    public void markCheckedOut() {
        ensureActive();
        this.status = CartStatus.CHECKED_OUT;
        touch();
    }

    public void markCancelled() {
        if (status == CartStatus.CHECKED_OUT) {
            // depende de tus reglas, pero lo permitimos
            this.status = CartStatus.CANCELLED;
            touch();
        } else if (status == CartStatus.ACTIVE) {
            this.status = CartStatus.CANCELLED;
            touch();
        }
    }

    public void markExpired() {
        if (status == CartStatus.ACTIVE) {
            this.status = CartStatus.EXPIRED;
            touch();
        }
    }
}
