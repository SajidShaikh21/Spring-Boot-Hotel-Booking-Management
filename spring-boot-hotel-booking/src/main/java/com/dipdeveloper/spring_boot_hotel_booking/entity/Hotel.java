package com.dipdeveloper.ai_spring_boot_hotel_booking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Hotel Entity representing a hotel in the booking system
 */
@Entity
@Table(name = "hotels")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "rooms")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Hotel name cannot be empty")
    @Column(nullable = false, unique = true)
    private String name;

    @NotBlank(message = "Hotel description cannot be empty")
    @Column(columnDefinition = "TEXT")
    private String description;

    @NotBlank(message = "Hotel address cannot be empty")
    @Column(nullable = false)
    private String address;

    @NotBlank(message = "Hotel city cannot be empty")
    @Column(nullable = false)
    private String city;

    @NotBlank(message = "Hotel state cannot be empty")
    @Column(nullable = false)
    private String state;

    @NotBlank(message = "Hotel zip code cannot be empty")
    @Column(nullable = false)
    private String zipCode;

    @NotBlank(message = "Hotel phone number cannot be empty")
    @Column(nullable = false)
    private String phoneNumber;

    @NotBlank(message = "Hotel email cannot be empty")
    @Column(nullable = false, unique = true)
    private String email;

    @NotNull(message = "Hotel rating cannot be null")
    @Positive(message = "Hotel rating must be positive")
    @Column(nullable = false)
    private Double rating;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Room> rooms;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

