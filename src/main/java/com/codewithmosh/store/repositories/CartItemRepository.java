package com.codewithmosh.store.repositories;

import com.codewithmosh.store.entities.Cart;
import com.codewithmosh.store.entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    public List<CartItem> findByProductId(Long productId);
}
