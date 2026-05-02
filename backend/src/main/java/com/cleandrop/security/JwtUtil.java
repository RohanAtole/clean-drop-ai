package com.cleandrop.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

/**
 * JwtUtil – Utility class for generating, parsing, and validating JWT tokens.
 * Uses HMAC-SHA256 signing with a configurable secret key.
 */
@Component
public class JwtUtil {

    /** Secret key read from application.properties */
    @Value("${jwt.secret}")
    private String jwtSecret;

    /** Token validity duration in milliseconds (default 24 hours) */
    @Value("${jwt.expiration}")
    private long jwtExpirationMs;

    /**
     * Build and sign a JWT token embedding the username and role as claims.
     *
     * @param username the loginname of the authenticated user
     * @param role     the role (ADMIN or CUSTOMER)
     * @return signed JWT string
     */
    public String generateToken(String username, String role) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationMs);

        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Extract the username (subject) from a JWT token.
     *
     * @param token the JWT string
     * @return the loginname embedded in the token
     */
    public String extractUsername(String token) {
        return parseClaims(token).getSubject();
    }

    /**
     * Extract the role claim from a JWT token.
     *
     * @param token the JWT string
     * @return the role string (ADMIN or CUSTOMER)
     */
    public String extractRole(String token) {
        return (String) parseClaims(token).get("role");
    }

    /**
     * Validate a JWT token – checks signature and expiry.
     *
     * @param token the JWT string
     * @return true if the token is valid, false otherwise
     */
    public boolean validateToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException exception) {
            return false;
        }
    }

    /**
     * Parse and return the Claims object from a JWT token.
     *
     * @param token the JWT string
     * @return Claims body
     */
    private Claims parseClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * Derive the HMAC signing key from the configured secret string.
     *
     * @return HMAC Key instance
     */
    private Key getSigningKey() {
        byte[] keyBytes = jwtSecret.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
