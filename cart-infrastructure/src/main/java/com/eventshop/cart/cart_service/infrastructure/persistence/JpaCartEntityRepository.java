package com.eventshop.cart.cart_service.infrastructure.persistence;

import com.eventshop.cart.cart_service.domain.cart.CartStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaCartEntityRepository extends JpaRepository<CartEntity, UUID> {

    Optional<CartEntity> findByUserIdAndStatus(UUID userId, CartStatus status);
}
