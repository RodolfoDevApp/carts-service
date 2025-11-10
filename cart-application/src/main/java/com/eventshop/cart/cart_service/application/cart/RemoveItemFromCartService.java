package com.eventshop.cart.cart_service.application.cart;

import com.eventshop.cart.cart_service.application.ports.out.CartRepository;
import com.eventshop.cart.cart_service.domain.cart.Cart;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class RemoveItemFromCartService {

    private final CartRepository cartRepository;

    public RemoveItemFromCartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Transactional
    public Cart handle(RemoveItemFromCartCommand command) {
        UUID userId = command.getUserId();

        Cart cart = cartRepository.findActiveByUserId(userId)
                .orElseGet(() -> Cart.createNew(userId));

        cart.removeItem(command.getSku());
        cartRepository.save(cart);

        return cart;
    }
}
