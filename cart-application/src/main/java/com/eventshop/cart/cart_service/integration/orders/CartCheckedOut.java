package com.eventshop.cart.cart_service.integration.orders;

import com.eventshop.messaging.core.primitives.Event;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class CartCheckedOut extends Event {

    private UUID cartId;
    private UUID userId;
    private Instant checkedOutAtUtc;
    private List<Line> lines;

    protected CartCheckedOut() {
        super();
    }

    public CartCheckedOut(UUID cartId,
                          UUID userId,
                          Instant checkedOutAtUtc,
                          List<Line> lines) {
        super();
        this.cartId = cartId;
        this.userId = userId;
        this.checkedOutAtUtc = checkedOutAtUtc;
        this.lines = lines;
    }

    public UUID getCartId() {
        return cartId;
    }

    public UUID getUserId() {
        return userId;
    }

    public Instant getCheckedOutAtUtc() {
        return checkedOutAtUtc;
    }

    public List<Line> getLines() {
        return lines;
    }

    public static class Line {
        private String sku;
        private int quantity;

        protected Line() {
        }

        public Line(String sku, int quantity) {
            this.sku = sku;
            this.quantity = quantity;
        }

        public String getSku() {
            return sku;
        }

        public int getQuantity() {
            return quantity;
        }
    }
}
