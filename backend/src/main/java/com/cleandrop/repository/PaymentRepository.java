package com.cleandrop.repository;

import com.cleandrop.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * PaymentRepository – Spring Data JPA repository for Payment entity.
 */
@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    /** Retrieve all payments made by a specific customer */
    @org.springframework.data.jpa.repository.Query("SELECT p FROM Payment p WHERE p.customer.cId = :customerId")
    List<Payment> findByCustomer_CId(@org.springframework.data.repository.query.Param("customerId") Long customerId);

    /** Find payment associated with a specific order */
    @org.springframework.data.jpa.repository.Query("SELECT p FROM Payment p WHERE p.order.oId = :orderId")
    Optional<Payment> findByOrder_OId(@org.springframework.data.repository.query.Param("orderId") Long orderId);
}
