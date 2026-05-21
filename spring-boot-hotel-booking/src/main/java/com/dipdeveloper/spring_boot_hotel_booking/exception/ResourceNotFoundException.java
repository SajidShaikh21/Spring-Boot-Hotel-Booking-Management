package com.dipdeveloper.ai_spring_boot_hotel_booking.exception;

/**
 * Custom exception for resource not found
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

