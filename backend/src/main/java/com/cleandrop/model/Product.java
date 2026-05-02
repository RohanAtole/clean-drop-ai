package com.cleandrop.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import java.math.BigDecimal;

/**
 * Product Entity – Represents a water purifier product in the CleanDrop AI system.
 * Maps to the `product` table in MySQL.
 */
@Entity
@Table(name = "product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    /** Primary key – auto-generated product ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pr_id")
    @com.fasterxml.jackson.annotation.JsonProperty("prId")
    private Long prId;

    /** Product display name */
    @NotBlank(message = "Product name is required")
    @Column(name = "name", nullable = false)
    private String name;

    /** Purification type (e.g., RO, UV, RO+UV+UF) */
    @Column(name = "type")
    private String type;

    /** Selling price in INR */
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    /** Comma-separated or prose list of features */
    @Column(name = "features", columnDefinition = "TEXT")
    private String features;

    /** Detailed product description */
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    /** Available stock count; cannot be negative */
    @Column(name = "stock")
    private Integer stock = 0;
}
