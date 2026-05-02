package com.cleandrop.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * LoginResponse DTO – Returned to the client upon a successful login.
 * Contains the JWT token and basic user info for client-side storage.
 */
@Data
@AllArgsConstructor
public class LoginResponse {

    /** JWT access token – should be stored in localStorage on the client */
    private String token;

    /** Role of the authenticated user: ADMIN or CUSTOMER */
    private String role;

    /** Unique ID of the authenticated user */
    private Long userId;

    /** Full display name of the authenticated user */
    private String fullname;

    /** Login name used for authentication */
    private String loginname;
}
