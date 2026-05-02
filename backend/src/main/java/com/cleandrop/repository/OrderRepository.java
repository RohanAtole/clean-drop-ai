package com.cleandrop.repository;

import com.cleandrop.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * OrderRepository – Spring Data JPA repository for Order entity.
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    /** Retrieve all orders placed by a specific customer */
    @org.springframework.data.jpa.repository.Query("SELECT o FROM Order o WHERE o.customer.cId = :customerId")
    List<Order> findByCustomer_CId(@org.springframework.data.repository.query.Param("customerId") Long customerId);

    /** Retrieve orders filtered by status (e.g., PENDING, ACCEPTED) */
    List<Order> findByStatus(Order.OrderStatus status);
}
