package com.cleandrop.repository;

import com.cleandrop.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * ProductRepository – Spring Data JPA repository for Product entity.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /** Search products by name containing the given keyword (case-insensitive) */
    List<Product> findByNameContainingIgnoreCase(String keyword);

    /** Filter products by purification type */
    List<Product> findByTypeIgnoreCase(String type);

    /** Find all products that have stock available */
    List<Product> findByStockGreaterThan(int minStock);
}
