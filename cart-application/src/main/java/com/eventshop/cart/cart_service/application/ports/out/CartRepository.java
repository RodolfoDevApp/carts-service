package com.eventshop.cart.cart_service.application.ports.out;

import com.eventshop.cart.cart_service.domain.cart.Cart;

import java.util.Optional;
import java.util.UUID;

public interface CartRepository {

    Optional<Cart> findActiveByUserId(UUID userId);

    Optional<Cart> findById(UUID cartId);

    void save(Cart cart);
}
