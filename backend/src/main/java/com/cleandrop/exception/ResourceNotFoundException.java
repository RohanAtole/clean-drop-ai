package com.cleandrop.exception;

/**
 * ResourceNotFoundException – Thrown when a requested resource cannot be found.
 * Results in a 404 Not Found HTTP response via GlobalExceptionHandler.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructs a ResourceNotFoundException with a descriptive message.
     *
     * @param message description of the missing resource
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
