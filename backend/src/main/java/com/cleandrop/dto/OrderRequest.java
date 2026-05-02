package com.cleandrop.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * OrderRequest DTO – Payload sent by a customer to place a new order.
 */
@Data
public class OrderRequest {

    /** ID of the product being ordered */
    @NotNull(message = "Product ID is required")
    private Long productId;

    /** ID of the customer placing the order */
    @NotNull(message = "Customer ID is required")
    private Long customerId;
}
