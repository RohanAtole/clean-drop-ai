package com.cleandrop.controller;

import com.cleandrop.dto.OrderRequest;
import com.cleandrop.model.Order;
import com.cleandrop.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * OrderController – REST endpoints for order management.
 *
 * POST   /api/orders                    – Place a new order (Customer)
 * GET    /api/orders                    – Get all orders (Admin)
 * GET    /api/orders/customer/{id}      – Get customer's orders (Customer)
 * PUT    /api/orders/{id}/status        – Update order status (Admin)
 * DELETE /api/orders/{id}               – Cancel order (Customer)
 */
@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /** Place a new order (Customer) */
    @PostMapping
    public ResponseEntity<Order> createOrder(@Valid @RequestBody OrderRequest request) {
        Order order = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    /** Get all orders in the system (Admin) */
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    /** Get all orders placed by a specific customer */
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Order>> getCustomerOrders(@PathVariable Long customerId) {
        return ResponseEntity.ok(orderService.getOrdersByCustomer(customerId));
    }

    /**
     * Update the status of an order (Admin only).
     * Accepts status in request body: { "status": "ACCEPTED" }
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id,
                                                    @RequestBody Map<String, String> body) {
        String newStatus = body.get("status");
        return ResponseEntity.ok(orderService.updateOrderStatus(id, newStatus));
    }

    /** Cancel an order (Customer – only PENDING orders) */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return ResponseEntity.ok(Map.of("message", "Order cancelled successfully"));
    }
}
