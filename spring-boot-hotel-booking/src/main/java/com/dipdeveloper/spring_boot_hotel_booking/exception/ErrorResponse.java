package com.dipdeveloper.ai_spring_boot_hotel_booking.exception;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Error Response class for API exceptions
 */
@Data
@Builder
public class ErrorResponse {

    private int status;
    private String error;
    private String message;
    private LocalDateTime timestamp;
    private String path;
}

