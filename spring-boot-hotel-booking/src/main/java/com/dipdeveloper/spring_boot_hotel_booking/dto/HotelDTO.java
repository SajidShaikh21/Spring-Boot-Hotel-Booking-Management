package com.dipdeveloper.ai_spring_boot_hotel_booking.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Hotel Data Transfer Object
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HotelDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    @NotBlank(message = "Hotel name cannot be empty")
    private String name;

    @NotBlank(message = "Hotel description cannot be empty")
    private String description;

    @NotBlank(message = "Hotel address cannot be empty")
    private String address;

    @NotBlank(message = "Hotel city cannot be empty")
    private String city;

    @NotBlank(message = "Hotel state cannot be empty")
    private String state;

    @NotBlank(message = "Hotel zip code cannot be empty")
    private String zipCode;

    @NotBlank(message = "Hotel phone number cannot be empty")
    private String phoneNumber;

    @NotBlank(message = "Hotel email cannot be empty")
    @Email(message = "Hotel email should be valid")
    private String email;

    @NotNull(message = "Hotel rating cannot be null")
    @Positive(message = "Hotel rating must be positive")
    private Double rating;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
