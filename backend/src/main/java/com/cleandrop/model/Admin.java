package com.cleandrop.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * Admin Entity – Represents an administrator account in the CleanDrop AI system.
 * Maps to the `admin` table in the MySQL database.
 */
@Entity
@Table(name = "admin")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Admin {

    /** Primary key – auto-generated admin ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "a_id")
    @com.fasterxml.jackson.annotation.JsonProperty("aId")
    private Long aId;

    /** Unique login username for the admin */
    @NotBlank(message = "Login name is required")
    @Column(name = "loginname", nullable = false, unique = true)
    private String loginname;

    /** BCrypt hashed password */
    @NotBlank(message = "Password is required")
    @Column(name = "password", nullable = false)
    private String password;

    /** Full display name of the admin */
    @NotBlank(message = "Full name is required")
    @Column(name = "fullname", nullable = false)
    private String fullname;

    /** Admin email address – must be unique and valid */
    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    /** Contact phone number */
    @Column(name = "contact")
    private String contact;

    /** Mailing/physical address */
    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    /** Gender of the admin (MALE / FEMALE / OTHER) */
    @Enumerated(EnumType.STRING)
    @Column(name = "gender")
    private Gender gender;

    /** Gender enumeration for strict type safety */
    public enum Gender { MALE, FEMALE, OTHER }
}
