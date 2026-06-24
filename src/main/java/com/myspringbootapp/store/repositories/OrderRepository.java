package com.myspringbootapp.store.repositories;

import com.myspringbootapp.store.entities.Order;
import com.myspringbootapp.store.entities.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @EntityGraph(attributePaths = "orderItems.product")
    public List<Order> findAllByCustomer(User customer);
}
