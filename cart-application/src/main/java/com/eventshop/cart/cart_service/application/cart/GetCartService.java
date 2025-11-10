package com.eventshop.cart.cart_service.application.cart;

import com.eventshop.cart.cart_service.application.ports.out.CartRepository;
import com.eventshop.cart.cart_service.domain.cart.Cart;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class GetCartService {

    private final CartRepository cartRepository;

    public GetCartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Transactional(readOnly = true)
    public Optional<Cart> handle(UUID userId) {
        return cartRepository.findActiveByUserId(userId);
    }
}
