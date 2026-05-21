package com.dipdeveloper.ai_spring_boot_hotel_booking.dto;

import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Room;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Room Data Transfer Object
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    @NotBlank(message = "Room number cannot be empty")
    private String roomNumber;

    @NotNull(message = "Room type cannot be null")
    private Room.RoomType roomType;

    @NotNull(message = "Capacity cannot be null")
    @Positive(message = "Capacity must be positive")
    private Integer capacity;

    @NotNull(message = "Price per night cannot be null")
    @Positive(message = "Price must be positive")
    private BigDecimal pricePerNight;

    @NotBlank(message = "Description cannot be empty")
    private String description;

    private Boolean available;

    @NotNull(message = "Hotel ID cannot be null")
    private Long hotelId;

    private String hotelName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
