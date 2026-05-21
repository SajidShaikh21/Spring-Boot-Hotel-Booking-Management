package com.dipdeveloper.ai_spring_boot_hotel_booking.service;

import com.dipdeveloper.ai_spring_boot_hotel_booking.dto.BookingDTO;
import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Booking;

import java.time.LocalDate;
import java.util.List;

/**
 * Service interface for Booking operations
 */
public interface BookingService {

    /**
     * Create a new booking
     */
    BookingDTO createBooking(BookingDTO bookingDTO);

    /**
     * Get booking by id
     */
    BookingDTO getBookingById(Long id);

    /**
     * Get all bookings
     */
    List<BookingDTO> getAllBookings();

    /**
     * Get bookings by guest email
     */
    List<BookingDTO> getBookingsByGuestEmail(String email);

    /**
     * Get bookings by guest name
     */
    List<BookingDTO> getBookingsByGuestName(String name);

    /**
     * Get bookings by room id
     */
    List<BookingDTO> getBookingsByRoomId(Long roomId);

    /**
     * Get active bookings by room id
     */
    List<BookingDTO> getActiveBookingsByRoomId(Long roomId);

    /**
     * Get bookings by status
     */
    List<BookingDTO> getBookingsByStatus(Booking.BookingStatus status);

    /**
     * Check room availability for given dates
     */
    boolean isRoomAvailable(Long roomId, LocalDate checkInDate, LocalDate checkOutDate);

    /**
     * Update booking
     */
    BookingDTO updateBooking(Long id, BookingDTO bookingDTO);

    /**
     * Cancel booking
     */
    BookingDTO cancelBooking(Long id);

    /**
     * Check in booking
     */
    BookingDTO checkInBooking(Long id);

    /**
     * Check out booking
     */
    BookingDTO checkOutBooking(Long id);

    /**
     * Delete booking
     */
    void deleteBooking(Long id);
}

