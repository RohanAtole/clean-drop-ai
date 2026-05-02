package com.cleandrop.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Order Entity – Represents a customer order for a water purifier product.
 * Maps to the `orders` table in MySQL with FK relationships to Customer and Product.
 */
@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    /** Primary key – auto-generated order ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "o_id")
    @com.fasterxml.jackson.annotation.JsonProperty("oId")
    private Long oId;

    /** The product associated with this order */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pr_id", nullable = false)
    private Product product;

    /** The customer who placed this order */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "c_id", nullable = false)
    private Customer customer;

    /** Date when the order was placed */
    @Column(name = "order_date")
    private LocalDate orderDate;

    /** Time when the order was placed */
    @Column(name = "order_time")
    private LocalTime orderTime;

    /** Current lifecycle status of the order */
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    @Builder.Default
    private OrderStatus status = OrderStatus.PENDING;

    /** Total fare / order amount */
    @Column(name = "fare", precision = 10, scale = 2)
    private BigDecimal fare;

    /** Lifecycle statuses an order can have */
    public enum OrderStatus {
        PENDING, ACCEPTED, REJECTED, CANCELLED, DELIVERED
    }
}
