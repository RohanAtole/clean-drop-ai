package com.cleandrop.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * LoginRequest DTO – Payload sent by a client when attempting to log in.
 * Carries the role, loginname, and raw (unhashed) password.
 */
@Data
public class LoginRequest {

    /** Role of the account: ADMIN or CUSTOMER */
    @NotBlank(message = "Role is required")
    private String role;

    /** The unique login username */
    @NotBlank(message = "Login name is required")
    private String loginname;

    /** The plain-text password (will be compared against stored BCrypt hash) */
    @NotBlank(message = "Password is required")
    private String password;
}
