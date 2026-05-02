package com.cleandrop.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;

/**
 * ProductRequest DTO – Payload for creating or updating a product.
 */
@Data
public class ProductRequest {

    /** Product display name */
    @NotNull(message = "Product name is required")
    private String name;

    /** Purification type (RO, UV, etc.) */
    private String type;

    /** Selling price */
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private BigDecimal price;

    /** Feature list as text */
    private String features;

    /** Full product description */
    private String description;

    /** Initial stock quantity */
    private Integer stock;
}
