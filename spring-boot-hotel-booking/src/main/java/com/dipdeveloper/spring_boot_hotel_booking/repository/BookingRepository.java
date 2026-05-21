package com.dipdeveloper.ai_spring_boot_hotel_booking.repository;

import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Booking entity
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    /**
     * Find all bookings by guest email
     */
    List<Booking> findByGuestEmail(String guestEmail);

    /**
     * Find all bookings by guest name
     */
    List<Booking> findByGuestName(String guestName);

    /**
     * Find all bookings by room id
     */
    List<Booking> findByRoomId(Long roomId);

    /**
     * Find active bookings by room id (not cancelled or checked out)
     */
    @Query("SELECT b FROM Booking b WHERE b.room.id = :roomId " +
            "AND b.status NOT IN ('CANCELLED', 'CHECKED_OUT')")
    List<Booking> findActiveBookingsByRoomId(@Param("roomId") Long roomId);

    /**
     * Find overlapping bookings for a room within date range
     */
    @Query("SELECT b FROM Booking b WHERE b.room.id = :roomId " +
            "AND b.status NOT IN ('CANCELLED') " +
            "AND (b.checkInDate < :checkOutDate AND b.checkOutDate > :checkInDate)")
    List<Booking> findOverlappingBookings(
            @Param("roomId") Long roomId,
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate
    );

    /**
     * Find all bookings by status
     */
    List<Booking> findByStatus(Booking.BookingStatus status);

    /**
     * Find bookings by room id and status
     */
    List<Booking> findByRoomIdAndStatus(Long roomId, Booking.BookingStatus status);

    /**
     * Count bookings for a guest
     */
    long countByGuestEmail(String email);
}

