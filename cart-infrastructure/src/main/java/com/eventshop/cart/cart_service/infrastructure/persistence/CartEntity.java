package com.eventshop.cart.cart_service.infrastructure.persistence;

import com.eventshop.cart.cart_service.domain.cart.Cart;
import com.eventshop.cart.cart_service.domain.cart.CartItem;
import com.eventshop.cart.cart_service.domain.cart.CartStatus;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Entity
@Table(name = "carts")
public class CartEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CartStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CartItemEntity> items = new ArrayList<>();

    protected CartEntity() {
    }

    private CartEntity(UUID id,
                       UUID userId,
                       CartStatus status,
                       Instant createdAt,
                       Instant updatedAt) {
        this.id = id;
        this.userId = userId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static CartEntity fromDomain(Cart cart) {
        CartEntity entity = new CartEntity(
                cart.getId(),
                cart.getUserId(),
                cart.getStatus(),
                cart.getCreatedAt(),
                cart.getUpdatedAt()
        );

        List<CartItemEntity> itemEntities = cart.getItems().stream()
                .map(item -> CartItemEntity.fromDomain(entity, item))
                .collect(Collectors.toList());

        entity.items.clear();
        entity.items.addAll(itemEntities);

        return entity;
    }

    public Cart toDomain() {
        List<CartItem> domainItems = items.stream()
                .map(CartItemEntity::toDomain)
                .collect(Collectors.toList());

        return Cart.reconstruct(
                id,
                userId,
                status,
                domainItems,
                createdAt,
                updatedAt
        );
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

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public List<CartItemEntity> getItems() {
        return items;
    }
}
