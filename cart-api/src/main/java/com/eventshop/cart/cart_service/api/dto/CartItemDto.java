package com.eventshop.cart.cart_service.api.dto;

import com.eventshop.cart.cart_service.domain.cart.CartItem;

public class CartItemDto {

    private String sku;
    private int quantity;

    public CartItemDto() {
    }

    public CartItemDto(String sku, int quantity) {
        this.sku = sku;
        this.quantity = quantity;
    }

    public static CartItemDto fromDomain(CartItem item) {
        return new CartItemDto(item.getSku(), item.getQuantity());
    }

    public String getSku() {
        return sku;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
