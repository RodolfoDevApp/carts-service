package com.eventshop.cart.cart_service.application.cart;

import com.eventshop.cart.cart_service.application.ports.out.CartRepository;
import com.eventshop.cart.cart_service.domain.cart.Cart;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class ClearCartService {

    private final CartRepository cartRepository;

    public ClearCartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Transactional
    public Cart handle(ClearCartCommand command) {
        UUID userId = command.getUserId();

        Cart cart = cartRepository.findActiveByUserId(userId)
                .orElseGet(() -> Cart.createNew(userId));

        cart.clear();
        cartRepository.save(cart);

        return cart;
    }
}
