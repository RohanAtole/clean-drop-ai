package com.cleandrop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * RegisterRequest DTO – Payload for registering a new Admin or Customer account.
 */
@Data
public class RegisterRequest {

    /** Role to register as: ADMIN or CUSTOMER */
    @NotBlank(message = "Role is required")
    private String role;

    /** Desired unique login username */
    @NotBlank(message = "Login name is required")
    private String loginname;

    /** Plain-text password (will be hashed before persisting) */
    @NotBlank(message = "Password is required")
    private String password;

    /** Full display name */
    @NotBlank(message = "Full name is required")
    private String fullname;

    /** Email address – validated for format */
    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    private String email;

    /** Contact phone number (optional) */
    private String contact;

    /** Mailing address (optional) */
    private String address;

    /** Gender: MALE, FEMALE, or OTHER */
    private String gender;
}
