package com.eventshop.cart.cart_service.application.cart;

import com.eventshop.cart.cart_service.application.outbox.OutboxWriter;
import com.eventshop.cart.cart_service.application.ports.out.CartRepository;
import com.eventshop.cart.cart_service.domain.cart.Cart;
import com.eventshop.cart.cart_service.domain.cart.CartItem;
import com.eventshop.cart.cart_service.domain.cart.CartStatus;
import com.eventshop.cart.cart_service.integration.orders.CartCheckedOut;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CheckoutCartService {

    private final CartRepository cartRepository;
    private final OutboxWriter outboxWriter;

    public CheckoutCartService(CartRepository cartRepository,
                               OutboxWriter outboxWriter) {
        this.cartRepository = cartRepository;
        this.outboxWriter = outboxWriter;
    }

    @Transactional
    public Cart handle(CheckoutCartCommand command) {
        UUID userId = command.getUserId();

        Cart cart = cartRepository.findActiveByUserId(userId)
                .orElseThrow(() -> new IllegalStateException("No active cart for user"));

        if (cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cannot checkout an empty cart");
        }

        // Cambiar estado
        cart.markCheckedOut();
        cartRepository.save(cart);

        // Construir evento de integracion
        List<CartCheckedOut.Line> lines = cart.getItems().stream()
                .map(this::toLine)
                .collect(Collectors.toList());

        CartCheckedOut event = new CartCheckedOut(
                cart.getId(),
                cart.getUserId(),
                Instant.now(),
                lines
        );

        outboxWriter.enqueue(event);

        return cart;
    }

    private CartCheckedOut.Line toLine(CartItem item) {
        return new CartCheckedOut.Line(item.getSku(), item.getQuantity());
    }
}
