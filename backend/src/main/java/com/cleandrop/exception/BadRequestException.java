package com.cleandrop.exception;

/**
 * BadRequestException – Thrown when the client sends an invalid request.
 * Results in a 400 Bad Request HTTP response via GlobalExceptionHandler.
 */
public class BadRequestException extends RuntimeException {

    /**
     * Constructs a BadRequestException with a descriptive message.
     *
     * @param message description of the invalid input
     */
    public BadRequestException(String message) {
        super(message);
    }
}
