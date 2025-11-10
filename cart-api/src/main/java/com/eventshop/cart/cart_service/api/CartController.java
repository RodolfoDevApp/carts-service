package com.eventshop.cart.cart_service.api;

import com.eventshop.cart.cart_service.api.dto.AddItemRequest;
import com.eventshop.cart.cart_service.api.dto.CartDto;
import com.eventshop.cart.cart_service.application.cart.*;
import com.eventshop.cart.cart_service.domain.cart.Cart;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final AddItemToCartService addItemToCartService;
    private final SetItemQuantityService setItemQuantityService;
    private final RemoveItemFromCartService removeItemFromCartService;
    private final ClearCartService clearCartService;
    private final CheckoutCartService checkoutCartService;
    private final GetCartService getCartService;

    private final String serviceName = "cart-service";

    public CartController(AddItemToCartService addItemToCartService,
                          SetItemQuantityService setItemQuantityService,
                          RemoveItemFromCartService removeItemFromCartService,
                          ClearCartService clearCartService,
                          CheckoutCartService checkoutCartService,
                          GetCartService getCartService) {
        this.addItemToCartService = addItemToCartService;
        this.setItemQuantityService = setItemQuantityService;
        this.removeItemFromCartService = removeItemFromCartService;
        this.clearCartService = clearCartService;
        this.checkoutCartService = checkoutCartService;
        this.getCartService = getCartService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<CartDto>> getCart(@PathVariable("userId") UUID userId) {
        Optional<Cart> maybeCart = getCartService.handle(userId);

        if (maybeCart.isEmpty()) {
            ApiResponse<CartDto> body = ApiResponseFactory.success(
                    200,
                    "cart is empty",
                    null,
                    null,
                    serviceName
            );
            return ResponseEntity.ok(body);
        }

        CartDto dto = CartDto.fromDomain(maybeCart.get());
        ApiResponse<CartDto> body = ApiResponseFactory.success(
                200,
                "cart retrieved",
                dto,
                null,
                serviceName
        );
        return ResponseEntity.ok(body);
    }

    @PostMapping("/{userId}/items")
    public ResponseEntity<ApiResponse<CartDto>> addItem(
            @PathVariable("userId") UUID userId,
            @Valid @RequestBody AddItemRequest request) {

        Cart cart = addItemToCartService.handle(
                new AddItemToCartCommand(userId, request.getSku(), request.getQuantity())
        );

        CartDto dto = CartDto.fromDomain(cart);
        ApiResponse<CartDto> body = ApiResponseFactory.success(
                200,
                "item added to cart",
                dto,
                null,
                serviceName
        );
        return ResponseEntity.ok(body);
    }

    @PutMapping("/{userId}/items/{sku}")
    public ResponseEntity<ApiResponse<CartDto>> setQuantity(
            @PathVariable("userId") UUID userId,
            @PathVariable("sku") String sku,
            @Valid @RequestBody AddItemRequest request) {

        Cart cart = setItemQuantityService.handle(
                new SetItemQuantityCommand(userId, sku, request.getQuantity())
        );

        CartDto dto = CartDto.fromDomain(cart);
        ApiResponse<CartDto> body = ApiResponseFactory.success(
                200,
                "item quantity updated",
                dto,
                null,
                serviceName
        );
        return ResponseEntity.ok(body);
    }

    @DeleteMapping("/{userId}/items/{sku}")
    public ResponseEntity<ApiResponse<CartDto>> removeItem(
            @PathVariable("userId") UUID userId,
            @PathVariable("sku") String sku) {

        Cart cart = removeItemFromCartService.handle(
                new RemoveItemFromCartCommand(userId, sku)
        );

        CartDto dto = CartDto.fromDomain(cart);
        ApiResponse<CartDto> body = ApiResponseFactory.success(
                200,
                "item removed from cart",
                dto,
                null,
                serviceName
        );
        return ResponseEntity.ok(body);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<CartDto>> clearCart(
            @PathVariable("userId") UUID userId) {

        Cart cart = clearCartService.handle(new ClearCartCommand(userId));

        CartDto dto = CartDto.fromDomain(cart);
        ApiResponse<CartDto> body = ApiResponseFactory.success(
                200,
                "cart cleared",
                dto,
                null,
                serviceName
        );
        return ResponseEntity.ok(body);
    }

    @PostMapping("/{userId}/checkout")
    public ResponseEntity<ApiResponse<CartDto>> checkout(
            @PathVariable("userId") UUID userId) {

        Cart cart = checkoutCartService.handle(new CheckoutCartCommand(userId));

        CartDto dto = CartDto.fromDomain(cart);
        ApiResponse<CartDto> body = ApiResponseFactory.success(
                HttpStatus.ACCEPTED.value(),
                "cart checked out, order will be created asynchronously",
                dto,
                null,
                serviceName
        );
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(body);
    }
}
