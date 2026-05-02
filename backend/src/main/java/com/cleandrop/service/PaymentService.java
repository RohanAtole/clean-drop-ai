package com.cleandrop.service;

import com.cleandrop.dto.PaymentRequest;
import com.cleandrop.exception.BadRequestException;
import com.cleandrop.exception.ResourceNotFoundException;
import com.cleandrop.model.Customer;
import com.cleandrop.model.Order;
import com.cleandrop.model.Payment;
import com.cleandrop.repository.CustomerRepository;
import com.cleandrop.repository.OrderRepository;
import com.cleandrop.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * PaymentService – Handles payment initiation and history retrieval.
 * Validates that the order is in ACCEPTED state before allowing payment.
 */
@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    /**
     * Initiate a new payment for an accepted order.
     *
     * @param request the payment payload
     * @return the saved Payment entity
     */
    public Payment initiatePayment(PaymentRequest request) {
        // Validate order existence and status
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + request.getOrderId()));

        if (order.getStatus() != Order.OrderStatus.ACCEPTED) {
            throw new BadRequestException("Payment can only be made for ACCEPTED orders");
        }

        // Validate customer
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + request.getCustomerId()));

        // Parse payment method
        Payment.PaymentMethod paymentMethod;
        try {
            paymentMethod = Payment.PaymentMethod.valueOf(request.getMethod().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid payment method: " + request.getMethod());
        }

        // Simulate payment success (in production: integrate a payment gateway)
        Payment payment = Payment.builder()
                .order(order)
                .customer(customer)
                .amount(request.getAmount())
                .method(paymentMethod)
                .status(Payment.PaymentStatus.SUCCESS)
                .payDate(LocalDate.now())
                .build();

        return paymentRepository.save(payment);
    }

    /**
     * Retrieve all payments (Admin access).
     *
     * @return list of all Payment records
     */
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    /**
     * Retrieve payment history for a specific customer.
     *
     * @param customerId the customer's ID
     * @return list of Payment records for that customer
     */
    public List<Payment> getPaymentsByCustomer(Long customerId) {
        return paymentRepository.findByCustomer_CId(customerId);
    }
}
