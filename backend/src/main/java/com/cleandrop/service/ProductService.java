package com.cleandrop.service;

import com.cleandrop.dto.ProductRequest;
import com.cleandrop.exception.BadRequestException;
import com.cleandrop.exception.ResourceNotFoundException;
import com.cleandrop.model.Product;
import com.cleandrop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ProductService – Business logic for managing water purifier products.
 * Supports CRUD operations for Admin and search/filter for Customers.
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    /**
     * Retrieve all products in the catalog.
     *
     * @return list of all Product entities
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Retrieve a single product by its ID.
     *
     * @param productId the product's primary key
     * @return the Product entity
     * @throws ResourceNotFoundException if not found
     */
    public Product getProductById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + productId));
    }

    /**
     * Search products by keyword in the name field.
     *
     * @param keyword search term
     * @return matching Product list
     */
    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }

    /**
     * Filter products by purification type.
     *
     * @param type filter type (e.g., "RO", "UV")
     * @return matching Product list
     */
    public List<Product> filterByType(String type) {
        return productRepository.findByTypeIgnoreCase(type);
    }

    /**
     * Create a new product (Admin only).
     *
     * @param request the product details
     * @return the saved Product entity
     */
    public Product createProduct(ProductRequest request) {
        Product product = Product.builder()
                .name(request.getName())
                .type(request.getType())
                .price(request.getPrice())
                .features(request.getFeatures())
                .description(request.getDescription())
                .stock(request.getStock() != null ? request.getStock() : 0)
                .build();

        return productRepository.save(product);
    }

    /**
     * Update an existing product (Admin only).
     *
     * @param productId ID of the product to update
     * @param request   updated product details
     * @return the updated Product entity
     */
    public Product updateProduct(Long productId, ProductRequest request) {
        Product product = getProductById(productId);

        product.setName(request.getName());
        product.setType(request.getType());
        product.setPrice(request.getPrice());
        product.setFeatures(request.getFeatures());
        product.setDescription(request.getDescription());
        if (request.getStock() != null) {
            product.setStock(request.getStock());
        }

        return productRepository.save(product);
    }

    /**
     * Delete a product by ID (Admin only).
     *
     * @param productId ID of the product to delete
     */
    public void deleteProduct(Long productId) {
        Product product = getProductById(productId);
        productRepository.delete(product);
    }
}
