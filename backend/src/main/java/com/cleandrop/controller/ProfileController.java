package com.cleandrop.controller;

import com.cleandrop.model.Admin;
import com.cleandrop.model.Customer;
import com.cleandrop.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ProfileController – REST endpoints for profile management.
 *
 * GET  /api/profile/admin/{id}          – View admin profile
 * PUT  /api/profile/admin/{id}          – Update admin profile
 * GET  /api/profile/customer/{id}       – View customer profile
 * PUT  /api/profile/customer/{id}       – Update customer profile
 * GET  /api/profile/customers           – Admin: list all customers
 */
@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    /** Get admin profile by ID */
    @GetMapping("/admin/{id}")
    public ResponseEntity<Admin> getAdminProfile(@PathVariable Long id) {
        return ResponseEntity.ok(profileService.getAdminProfile(id));
    }

    /** Update admin profile */
    @PutMapping("/admin/{id}")
    public ResponseEntity<Admin> updateAdminProfile(@PathVariable Long id, @RequestBody Admin admin) {
        return ResponseEntity.ok(profileService.updateAdminProfile(id, admin));
    }

    /** Get customer profile by ID */
    @GetMapping("/customer/{id}")
    public ResponseEntity<Customer> getCustomerProfile(@PathVariable Long id) {
        return ResponseEntity.ok(profileService.getCustomerProfile(id));
    }

    /** Update customer profile */
    @PutMapping("/customer/{id}")
    public ResponseEntity<Customer> updateCustomerProfile(@PathVariable Long id, @RequestBody Customer customer) {
        return ResponseEntity.ok(profileService.updateCustomerProfile(id, customer));
    }

    /** List all registered customers (Admin only) */
    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(profileService.getAllCustomers());
    }
}
