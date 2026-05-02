package com.cleandrop.controller;

import com.cleandrop.dto.LoginRequest;
import com.cleandrop.dto.LoginResponse;
import com.cleandrop.dto.RegisterRequest;
import com.cleandrop.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * AuthController – REST endpoints for user registration and login.
 * These endpoints are publicly accessible (no JWT required).
 *
 * POST /api/auth/register – Register a new Admin or Customer
 * POST /api/auth/login    – Login and receive JWT token
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Register a new user account.
     *
     * @param request validated RegisterRequest payload
     * @return success message
     */
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@Valid @RequestBody RegisterRequest request) {
        String message = authService.register(request);
        return ResponseEntity.ok(Map.of("message", message));
    }

    /**
     * Authenticate a user and issue a JWT token.
     *
     * @param request validated LoginRequest payload
     * @return LoginResponse containing JWT and user info
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
