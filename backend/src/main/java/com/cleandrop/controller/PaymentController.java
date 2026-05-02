package com.cleandrop.controller;

import com.cleandrop.dto.PaymentRequest;
import com.cleandrop.model.Payment;
import com.cleandrop.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * PaymentController – REST endpoints for payment operations.
 *
 * POST  /api/payments                  – Initiate a payment (Customer)
 * GET   /api/payments                  – Get all payments (Admin)
 * GET   /api/payments/customer/{id}    – Get customer payment history
 */
@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    /** Initiate a payment for an accepted order (Customer) */
    @PostMapping
    public ResponseEntity<Payment> initiatePayment(@Valid @RequestBody PaymentRequest request) {
        Payment payment = paymentService.initiatePayment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(payment);
    }

    /** Get all payment records (Admin) */
    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    /** Get payment history for a specific customer */
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Payment>> getCustomerPayments(@PathVariable Long customerId) {
        return ResponseEntity.ok(paymentService.getPaymentsByCustomer(customerId));
    }
}
