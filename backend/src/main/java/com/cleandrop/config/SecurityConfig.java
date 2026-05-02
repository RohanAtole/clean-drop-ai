package com.cleandrop.config;

import com.cleandrop.security.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/**
 * SecurityConfig – Configures Spring Security with JWT-based stateless authentication.
 * Defines public endpoints (auth, GET products) and role-based access rules.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthFilter jwtAuthFilter;

    /**
     * Define the Security Filter Chain with CORS, CSRF, session, and endpoint rules.
     *
     * @param http HttpSecurity builder
     * @return configured SecurityFilterChain
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Enable CORS with our configuration bean
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))

            // Disable CSRF – not needed for stateless JWT REST API
            .csrf(csrf -> csrf.disable())

            // Stateless session – no HTTP sessions
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            // Define authorization rules
            .authorizeHttpRequests(auth -> auth
                // ── Public endpoints ───────────────────────────────────────
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/chatbot/ask").permitAll()

                // ── Admin-only endpoints ────────────────────────────────────
                .requestMatchers(HttpMethod.POST,   "/api/products/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT,    "/api/products/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/products/**").hasRole("ADMIN")
                
                // Specific customer paths must come BEFORE general /orders/** rules
                .requestMatchers(HttpMethod.GET,    "/api/orders/customer/**").hasRole("CUSTOMER")
                .requestMatchers(HttpMethod.GET,    "/api/orders/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT,    "/api/orders/**").hasRole("ADMIN")
                
                .requestMatchers(HttpMethod.GET,    "/api/payments/customer/**").hasRole("CUSTOMER")
                .requestMatchers(HttpMethod.GET,    "/api/payments/**").hasRole("ADMIN")
                
                .requestMatchers(HttpMethod.POST,   "/api/chatbot/manage").hasRole("ADMIN")

                // ── All other requests require authentication ────────────────
                .anyRequest().authenticated()
            )

            // Register JWT filter before Spring's UsernamePasswordAuthenticationFilter
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * BCrypt password encoder bean used throughout the application.
     *
     * @return BCryptPasswordEncoder instance
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * CORS configuration allowing the frontend origin to communicate with the API.
     *
     * @return CorsConfigurationSource with permissive dev settings
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOriginPatterns(List.of("*"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
