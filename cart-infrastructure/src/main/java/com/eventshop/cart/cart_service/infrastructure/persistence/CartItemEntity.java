package com.eventshop.cart.cart_service.infrastructure.persistence;

import com.eventshop.cart.cart_service.domain.cart.CartItem;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "cart_items")
public class CartItemEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    private CartEntity cart;

    @Column(name = "sku", nullable = false)
    private String sku;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    protected CartItemEntity() {
    }

    private CartItemEntity(UUID id, CartEntity cart, String sku, int quantity) {
        this.id = id;
        this.cart = cart;
        this.sku = sku;
        this.quantity = quantity;
    }

    public static CartItemEntity fromDomain(CartEntity cart, CartItem item) {
        return new CartItemEntity(
                UUID.randomUUID(),
                cart,
                item.getSku(),
                item.getQuantity()
        );
    }

    public CartItem toDomain() {
        return new CartItem(sku, quantity);
    }

    public UUID getId() {
        return id;
    }

    public CartEntity getCart() {
        return cart;
    }

    public String getSku() {
        return sku;
    }

    public int getQuantity() {
        return quantity;
    }
}
