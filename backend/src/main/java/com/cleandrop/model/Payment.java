package com.cleandrop.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Payment Entity – Represents a payment transaction for an order.
 * Maps to the `payment` table in MySQL.
 */
@Entity
@Table(name = "payment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    /** Primary key – auto-generated payment ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "p_id")
    @com.fasterxml.jackson.annotation.JsonProperty("pId")
    private Long pId;

    /** The order this payment belongs to */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "o_id", nullable = false)
    private Order order;

    /** The customer making the payment */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "c_id", nullable = false)
    private Customer customer;

    /** Amount paid */
    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    /** Payment method chosen by the customer */
    @Enumerated(EnumType.STRING)
    @Column(name = "method", nullable = false)
    private PaymentMethod method;

    /** Current status of the payment */
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    @Builder.Default
    private PaymentStatus status = PaymentStatus.PENDING;

    /** Date the payment was initiated */
    @Column(name = "pay_date")
    private LocalDate payDate;

    /** Supported payment methods */
    public enum PaymentMethod { UPI, CARD, NET_BANKING }

    /** Payment lifecycle states */
    public enum PaymentStatus { PENDING, SUCCESS, FAILED }
}
