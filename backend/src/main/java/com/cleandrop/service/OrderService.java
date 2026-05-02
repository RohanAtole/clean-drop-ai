package com.cleandrop.service;

import com.cleandrop.dto.OrderRequest;
import com.cleandrop.exception.BadRequestException;
import com.cleandrop.exception.ResourceNotFoundException;
import com.cleandrop.model.Customer;
import com.cleandrop.model.Order;
import com.cleandrop.model.Product;
import com.cleandrop.repository.CustomerRepository;
import com.cleandrop.repository.OrderRepository;
import com.cleandrop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * OrderService – Business logic for the Orders module.
 * Customers can place and cancel orders; admins can view all and update statuses.
 */
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    /**
     * Place a new order for a customer.
     * Checks stock availability before persisting.
     *
     * @param request order placement payload
     * @return the saved Order entity
     */
    public Order createOrder(OrderRequest request) {
        // Validate customer existence
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + request.getCustomerId()));

        // Validate product existence and stock
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + request.getProductId()));

        if (product.getStock() <= 0) {
            throw new BadRequestException("Product is out of stock: " + product.getName());
        }

        // Decrement stock
        product.setStock(product.getStock() - 1);
        productRepository.save(product);

        // Build the Order entity
        Order order = Order.builder()
                .customer(customer)
                .product(product)
                .orderDate(LocalDate.now())
                .orderTime(LocalTime.now())
                .status(Order.OrderStatus.PENDING)
                .fare(product.getPrice())
                .build();

        return orderRepository.save(order);
    }

    /**
     * Retrieve all orders in the system (Admin access).
     *
     * @return list of all orders
     */
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    /**
     * Retrieve orders belonging to a specific customer.
     *
     * @param customerId the customer's ID
     * @return list of orders for that customer
     */
    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByCustomer_CId(customerId);
    }

    /**
     * Update the status of an order (Admin action: ACCEPTED / REJECTED / DELIVERED).
     *
     * @param orderId   the order's ID
     * @param newStatus the new status string
     * @return the updated Order entity
     */
    public Order updateOrderStatus(Long orderId, String newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + orderId));

        try {
            order.setStatus(Order.OrderStatus.valueOf(newStatus.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid order status: " + newStatus);
        }

        return orderRepository.save(order);
    }

    /**
     * Cancel an order (Customer action – only PENDING orders can be cancelled).
     * Restores the product stock upon cancellation.
     *
     * @param orderId the order's ID
     */
    public void cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + orderId));

        if (order.getStatus() != Order.OrderStatus.PENDING) {
            throw new BadRequestException("Only PENDING orders can be cancelled");
        }

        // Restore product stock
        Product product = order.getProduct();
        product.setStock(product.getStock() + 1);
        productRepository.save(product);

        order.setStatus(Order.OrderStatus.CANCELLED);
        orderRepository.save(order);
    }
}
