package com.cleandrop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

/**
 * PaymentRequest DTO – Payload sent by a customer to initiate a payment.
 */
@Data
public class PaymentRequest {

    /** ID of the order being paid for */
    @NotNull(message = "Order ID is required")
    private Long orderId;

    /** ID of the customer making the payment */
    @NotNull(message = "Customer ID is required")
    private Long customerId;

    /** Amount to be charged */
    @NotNull(message = "Amount is required")
    private BigDecimal amount;

    /** Payment method: UPI, CARD, or NET_BANKING */
    @NotBlank(message = "Payment method is required")
    private String method;
}
