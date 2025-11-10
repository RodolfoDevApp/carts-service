package com.eventshop.cart.cart_service.infrastructure.persistence;

import com.eventshop.cart.cart_service.application.ports.out.CartRepository;
import com.eventshop.cart.cart_service.domain.cart.Cart;
import com.eventshop.cart.cart_service.domain.cart.CartStatus;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaCartRepositoryAdapter implements CartRepository {

    private final JpaCartEntityRepository jpaRepository;

    public JpaCartRepositoryAdapter(JpaCartEntityRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cart> findActiveByUserId(UUID userId) {
        return jpaRepository
                .findByUserIdAndStatus(userId, CartStatus.ACTIVE)
                .map(CartEntity::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cart> findById(UUID cartId) {
        return jpaRepository.findById(cartId).map(CartEntity::toDomain);
    }

    @Override
    @Transactional
    public void save(Cart cart) {
        CartEntity entity = CartEntity.fromDomain(cart);
        jpaRepository.save(entity);
    }
}
