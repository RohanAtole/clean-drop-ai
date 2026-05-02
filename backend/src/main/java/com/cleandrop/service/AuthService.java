package com.cleandrop.service;

import com.cleandrop.dto.LoginRequest;
import com.cleandrop.dto.LoginResponse;
import com.cleandrop.dto.RegisterRequest;
import com.cleandrop.exception.BadRequestException;
import com.cleandrop.exception.ResourceNotFoundException;
import com.cleandrop.model.Admin;
import com.cleandrop.model.Customer;
import com.cleandrop.repository.AdminRepository;
import com.cleandrop.repository.CustomerRepository;
import com.cleandrop.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * AuthService – Handles user registration and login for both Admin and Customer roles.
 * Validates credentials, hashes passwords, and issues JWT tokens.
 */
@Service
public class AuthService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * Register a new Admin or Customer account.
     * Validates uniqueness of loginname and email before persisting.
     *
     * @param request the registration payload
     * @return a success message string
     */
    public String register(RegisterRequest request) {
        String role = request.getRole().toUpperCase();

        if ("ADMIN".equals(role)) {
            // Check for duplicate admin credentials
            if (adminRepository.existsByLoginname(request.getLoginname())) {
                throw new BadRequestException("Admin loginname already exists: " + request.getLoginname());
            }
            if (adminRepository.existsByEmail(request.getEmail())) {
                throw new BadRequestException("Admin email already registered: " + request.getEmail());
            }

            // Build and persist the Admin entity
            Admin admin = Admin.builder()
                    .loginname(request.getLoginname())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .fullname(request.getFullname())
                    .email(request.getEmail())
                    .contact(request.getContact())
                    .address(request.getAddress())
                    .gender(request.getGender() != null
                            ? Admin.Gender.valueOf(request.getGender().toUpperCase())
                            : null)
                    .build();

            adminRepository.save(admin);
            return "Admin registered successfully";

        } else if ("CUSTOMER".equals(role)) {
            // Check for duplicate customer credentials
            if (customerRepository.existsByLoginname(request.getLoginname())) {
                throw new BadRequestException("Customer loginname already exists: " + request.getLoginname());
            }
            if (customerRepository.existsByEmail(request.getEmail())) {
                throw new BadRequestException("Customer email already registered: " + request.getEmail());
            }

            // Build and persist the Customer entity
            Customer customer = Customer.builder()
                    .loginname(request.getLoginname())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .fullname(request.getFullname())
                    .email(request.getEmail())
                    .contact(request.getContact())
                    .address(request.getAddress())
                    .gender(request.getGender() != null
                            ? Customer.Gender.valueOf(request.getGender().toUpperCase())
                            : null)
                    .build();

            customerRepository.save(customer);
            return "Customer registered successfully";

        } else {
            throw new BadRequestException("Invalid role. Must be ADMIN or CUSTOMER");
        }
    }

    /**
     * Authenticate a user (Admin or Customer) and return a JWT LoginResponse.
     *
     * @param request the login payload (role, loginname, password)
     * @return LoginResponse with JWT token and user details
     */
    public LoginResponse login(LoginRequest request) {
        String role = request.getRole().toUpperCase();

        if ("ADMIN".equals(role)) {
            Admin admin = adminRepository.findByLoginname(request.getLoginname())
                    .orElseThrow(() -> new ResourceNotFoundException("Admin not found: " + request.getLoginname()));

            if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
                throw new BadRequestException("Invalid password for admin");
            }

            String token = jwtUtil.generateToken(admin.getLoginname(), "ADMIN");
            return new LoginResponse(token, "ADMIN", admin.getAId(), admin.getFullname(), admin.getLoginname());

        } else if ("CUSTOMER".equals(role)) {
            Customer customer = customerRepository.findByLoginname(request.getLoginname())
                    .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + request.getLoginname()));

            if (!passwordEncoder.matches(request.getPassword(), customer.getPassword())) {
                throw new BadRequestException("Invalid password for customer");
            }

            String token = jwtUtil.generateToken(customer.getLoginname(), "CUSTOMER");
            return new LoginResponse(token, "CUSTOMER", customer.getCId(), customer.getFullname(), customer.getLoginname());

        } else {
            throw new BadRequestException("Invalid role. Must be ADMIN or CUSTOMER");
        }
    }
}
