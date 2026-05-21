package com.dipdeveloper.ai_spring_boot_hotel_booking.dto;

import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Booking;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Booking Data Transfer Object
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    @NotNull(message = "Room ID cannot be null")
    private Long roomId;

    private String roomNumber;

    @NotBlank(message = "Guest name cannot be empty")
    private String guestName;

    @NotBlank(message = "Guest email cannot be empty")
    @Email(message = "Guest email should be valid")
    private String guestEmail;

    @NotBlank(message = "Guest phone number cannot be empty")
    private String guestPhoneNumber;

    @NotNull(message = "Check-in date cannot be null")
    private LocalDate checkInDate;

    @NotNull(message = "Check-out date cannot be null")
    private LocalDate checkOutDate;

    @NotNull(message = "Total price cannot be null")
    private BigDecimal totalPrice;

    @NotNull(message = "Booking status cannot be null")
    private Booking.BookingStatus status;

    private String specialRequests;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
