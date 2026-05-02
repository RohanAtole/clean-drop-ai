package com.cleandrop.controller;

import com.cleandrop.dto.ProductRequest;
import com.cleandrop.model.Product;
import com.cleandrop.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ProductController – REST endpoints for product management.
 *
 * GET    /api/products              – List all products (public)
 * GET    /api/products/{id}         – Get product by ID (public)
 * GET    /api/products/search       – Search products by keyword (public)
 * GET    /api/products/filter       – Filter products by type (public)
 * POST   /api/products              – Create product (Admin)
 * PUT    /api/products/{id}         – Update product (Admin)
 * DELETE /api/products/{id}         – Delete product (Admin)
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService productService;

    /** List all products in the catalog */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    /** Get a specific product by its ID */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    /** Search products by name keyword */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        return ResponseEntity.ok(productService.searchProducts(keyword));
    }

    /** Filter products by purification type */
    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterByType(@RequestParam String type) {
        return ResponseEntity.ok(productService.filterByType(type));
    }

    /** Create a new product (Admin only) */
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductRequest request) {
        Product created = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /** Update an existing product (Admin only) */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,
                                                  @Valid @RequestBody ProductRequest request) {
        return ResponseEntity.ok(productService.updateProduct(id, request));
    }

    /** Delete a product (Admin only) */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
