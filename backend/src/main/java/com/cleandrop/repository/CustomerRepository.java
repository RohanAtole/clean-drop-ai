package com.cleandrop.repository;

import com.cleandrop.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * CustomerRepository – Spring Data JPA repository for Customer entity.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    /** Find a customer by their unique login username */
    Optional<Customer> findByLoginname(String loginname);

    /** Find a customer by their email address */
    Optional<Customer> findByEmail(String email);

    /** Check whether a loginname already exists */
    boolean existsByLoginname(String loginname);

    /** Check whether an email is already registered */
    boolean existsByEmail(String email);
}
