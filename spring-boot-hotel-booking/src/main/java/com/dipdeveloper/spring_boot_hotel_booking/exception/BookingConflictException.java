package com.dipdeveloper.ai_spring_boot_hotel_booking.exception;

/**
 * Custom exception for booking conflicts
 */
public class BookingConflictException extends RuntimeException {

    public BookingConflictException(String message) {
        super(message);
    }

    public BookingConflictException(String message, Throwable cause) {
        super(message, cause);
    }
}

