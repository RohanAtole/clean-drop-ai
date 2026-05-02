package com.cleandrop.service;

import com.cleandrop.exception.ResourceNotFoundException;
import com.cleandrop.model.Admin;
import com.cleandrop.model.Customer;
import com.cleandrop.repository.AdminRepository;
import com.cleandrop.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ProfileService – Provides profile view and update operations for Admin and Customer.
 * Admin can view all customers; customers can view/update their own profile.
 */
@Service
public class ProfileService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private CustomerRepository customerRepository;

    /**
     * Retrieve an Admin's profile by ID.
     *
     * @param adminId the admin's primary key
     * @return Admin entity
     */
    public Admin getAdminProfile(Long adminId) {
        return adminRepository.findById(adminId)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found: " + adminId));
    }

    /**
     * Update an Admin's profile information (non-sensitive fields only).
     *
     * @param adminId the admin's primary key
     * @param updated the Admin entity with new field values
     * @return saved Admin entity
     */
    public Admin updateAdminProfile(Long adminId, Admin updated) {
        Admin admin = getAdminProfile(adminId);
        admin.setFullname(updated.getFullname());
        admin.setEmail(updated.getEmail());
        admin.setContact(updated.getContact());
        admin.setAddress(updated.getAddress());
        admin.setGender(updated.getGender());
        return adminRepository.save(admin);
    }

    /**
     * Retrieve a Customer's profile by ID.
     *
     * @param customerId the customer's primary key
     * @return Customer entity
     */
    public Customer getCustomerProfile(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + customerId));
    }

    /**
     * Update a Customer's profile information.
     *
     * @param customerId the customer's primary key
     * @param updated    the Customer entity with new field values
     * @return saved Customer entity
     */
    public Customer updateCustomerProfile(Long customerId, Customer updated) {
        Customer customer = getCustomerProfile(customerId);
        customer.setFullname(updated.getFullname());
        customer.setEmail(updated.getEmail());
        customer.setContact(updated.getContact());
        customer.setAddress(updated.getAddress());
        customer.setGender(updated.getGender());
        return customerRepository.save(customer);
    }

    /**
     * Retrieve all registered customers (Admin only).
     *
     * @return list of all Customer entities
     */
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}
