package com.restaurant.backend.common.exception;
/**
 * Exception thrown when a requested resource cannot be found.
 *
 * Examples:
 * - User not found.
 * - Food item not found.
 * - Reservation not found.
 *
 * Represents HTTP 404 Not Found.
 */
public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
