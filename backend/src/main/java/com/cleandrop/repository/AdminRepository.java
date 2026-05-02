package com.cleandrop.repository;

import com.cleandrop.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * AdminRepository – Spring Data JPA repository for Admin entity.
 * Provides standard CRUD operations and custom finder methods.
 */
@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    /** Find an admin by their unique login username */
    Optional<Admin> findByLoginname(String loginname);

    /** Find an admin by their email address */
    Optional<Admin> findByEmail(String email);

    /** Check whether a loginname already exists */
    boolean existsByLoginname(String loginname);

    /** Check whether an email is already registered */
    boolean existsByEmail(String email);
}
