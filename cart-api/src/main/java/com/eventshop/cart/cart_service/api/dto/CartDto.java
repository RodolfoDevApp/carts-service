package com.eventshop.cart.cart_service.api.dto;

import com.eventshop.cart.cart_service.domain.cart.Cart;
import com.eventshop.cart.cart_service.domain.cart.CartItem;
import com.eventshop.cart.cart_service.domain.cart.CartStatus;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class CartDto {

    private UUID id;
    private UUID userId;
    private CartStatus status;
    private Instant createdAt;
    private Instant updatedAt;
    private List<CartItemDto> items;

    public CartDto() {
    }

    public CartDto(UUID id,
                   UUID userId,
                   CartStatus status,
                   Instant createdAt,
                   Instant updatedAt,
                   List<CartItemDto> items) {
        this.id = id;
        this.userId = userId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.items = items;
    }

    public static CartDto fromDomain(Cart cart) {
        List<CartItemDto> itemDtos = cart.getItems().stream()
                .map(CartItemDto::fromDomain)
                .collect(Collectors.toList());

        return new CartDto(
                cart.getId(),
                cart.getUserId(),
                cart.getStatus(),
                cart.getCreatedAt(),
                cart.getUpdatedAt(),
                itemDtos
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

    public List<CartItemDto> getItems() {
        return items;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public void setStatus(CartStatus status) {
        this.status = status;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setItems(List<CartItemDto> items) {
        this.items = items;
    }
}
