package com.restaurant.backend.common.exception;

/**
 * Exception thrown when the client sends invalid data or violates business rules.
 *
 * Examples:
 * - Email already exists.
 * - Username already exists.
 * - Invalid password format.
 * - Request data does not meet business requirements.
 *
 * This exception will be handled and returned as HTTP 400 Bad Request.
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }

}