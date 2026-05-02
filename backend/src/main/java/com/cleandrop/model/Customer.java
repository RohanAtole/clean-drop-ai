package com.cleandrop.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * Customer Entity – Represents a registered customer in the CleanDrop AI system.
 * Maps to the `customer` table in the MySQL database.
 */
@Entity
@Table(name = "customer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    /** Primary key – auto-generated customer ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "c_id")
    @com.fasterxml.jackson.annotation.JsonProperty("cId")
    private Long cId;

    /** Unique login username for the customer */
    @NotBlank(message = "Login name is required")
    @Column(name = "loginname", nullable = false, unique = true)
    private String loginname;

    /** BCrypt hashed password */
    @NotBlank(message = "Password is required")
    @Column(name = "password", nullable = false)
    private String password;

    /** Full display name of the customer */
    @NotBlank(message = "Full name is required")
    @Column(name = "fullname", nullable = false)
    private String fullname;

    /** Customer email address – must be unique and valid */
    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    /** Contact phone number */
    @Column(name = "contact")
    private String contact;

    /** Shipping / home address */
    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    /** Gender of the customer (MALE / FEMALE / OTHER) */
    @Enumerated(EnumType.STRING)
    @Column(name = "gender")
    private Gender gender;

    /** Gender enumeration shared with the Admin entity pattern */
    public enum Gender { MALE, FEMALE, OTHER }
}
