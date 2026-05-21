package com.dipdeveloper.ai_spring_boot_hotel_booking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Booking Entity representing a room booking
 */
@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "room")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Room cannot be null")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @NotBlank(message = "Guest name cannot be empty")
    @Column(nullable = false)
    private String guestName;

    @NotBlank(message = "Guest email cannot be empty")
    @Email(message = "Guest email should be valid")
    @Column(nullable = false)
    private String guestEmail;

    @NotBlank(message = "Guest phone number cannot be empty")
    @Column(nullable = false)
    private String guestPhoneNumber;

    @NotNull(message = "Check-in date cannot be null")
    @Column(nullable = false)
    private LocalDate checkInDate;

    @NotNull(message = "Check-out date cannot be null")
    @Column(nullable = false)
    private LocalDate checkOutDate;

    @NotNull(message = "Total price cannot be null")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @NotNull(message = "Booking status cannot be null")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    @Column(columnDefinition = "TEXT")
    private String specialRequests;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    /**
     * Enum for Booking Status
     */
    public enum BookingStatus {
        PENDING("Pending"),
        CONFIRMED("Confirmed"),
        CHECKED_IN("Checked In"),
        CHECKED_OUT("Checked Out"),
        CANCELLED("Cancelled");

        private final String displayName;

        BookingStatus(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }
}

