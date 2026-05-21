package com.dipdeveloper.ai_spring_boot_hotel_booking.controller;

import com.dipdeveloper.ai_spring_boot_hotel_booking.dto.BookingDTO;
import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Booking;
import com.dipdeveloper.ai_spring_boot_hotel_booking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * REST Controller for Booking operations
 */
@RestController
@RequestMapping("/api/v1/bookings")
@AllArgsConstructor
@Tag(name = "Booking Management", description = "APIs for managing hotel bookings, including reservation, check-in/check-out, and availability checking")
public class BookingController {

    private final BookingService bookingService;

    /**
     * Create a new booking
     */
    @PostMapping
    @Operation(
            summary = "Create a new booking",
            description = "Creates a new booking for a room with automatic price calculation. Checks room availability before booking."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Booking created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "Room not found"),
            @ApiResponse(responseCode = "409", description = "Room not available for selected dates"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<BookingDTO> createBooking(@RequestBody BookingDTO bookingDTO) {
        BookingDTO createdBooking = bookingService.createBooking(bookingDTO);
        return new ResponseEntity<>(createdBooking, HttpStatus.CREATED);
    }

    /**
     * Get booking by id
     */
    @GetMapping("/{id}")
    @Operation(
            summary = "Get booking by ID",
            description = "Retrieves a specific booking by its unique identifier"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking found"),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<BookingDTO> getBookingById(
            @Parameter(description = "Booking ID", required = true, example = "1")
            @PathVariable Long id) {
        BookingDTO booking = bookingService.getBookingById(id);
        return new ResponseEntity<>(booking, HttpStatus.OK);
    }

    /**
     * Get all bookings
     */
    @GetMapping
    @Operation(
            summary = "Get all bookings",
            description = "Retrieves a list of all bookings in the system"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Bookings retrieved successfully"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<BookingDTO>> getAllBookings() {
        List<BookingDTO> bookings = bookingService.getAllBookings();
        return new ResponseEntity<>(bookings, HttpStatus.OK);
    }

    /**
     * Get bookings by guest email
     */
    @GetMapping("/guest/email/{email}")
    @Operation(
            summary = "Get bookings by guest email",
            description = "Retrieves all bookings associated with a specific guest email address"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Bookings found"),
            @ApiResponse(responseCode = "404", description = "No bookings found for this email"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<BookingDTO>> getBookingsByGuestEmail(
            @Parameter(description = "Guest email address", required = true, example = "john.doe@email.com")
            @PathVariable String email) {
        List<BookingDTO> bookings = bookingService.getBookingsByGuestEmail(email);
        return new ResponseEntity<>(bookings, HttpStatus.OK);
    }

    /**
     * Get bookings by guest name
     */
    @GetMapping("/guest/name/{name}")
    @Operation(
            summary = "Get bookings by guest name",
            description = "Retrieves all bookings associated with a specific guest name"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Bookings found"),
            @ApiResponse(responseCode = "404", description = "No bookings found for this name"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<BookingDTO>> getBookingsByGuestName(
            @Parameter(description = "Guest name", required = true, example = "John Doe")
            @PathVariable String name) {
        List<BookingDTO> bookings = bookingService.getBookingsByGuestName(name);
        return new ResponseEntity<>(bookings, HttpStatus.OK);
    }

    /**
     * Get bookings by room id
     */
    @GetMapping("/room/{roomId}")
    @Operation(
            summary = "Get bookings by room ID",
            description = "Retrieves all bookings for a specific room"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Bookings found"),
            @ApiResponse(responseCode = "404", description = "Room not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<BookingDTO>> getBookingsByRoomId(
            @Parameter(description = "Room ID", required = true, example = "1")
            @PathVariable Long roomId) {
        List<BookingDTO> bookings = bookingService.getBookingsByRoomId(roomId);
        return new ResponseEntity<>(bookings, HttpStatus.OK);
    }

    /**
     * Get active bookings by room id
     */
    @GetMapping("/room/{roomId}/active")
    @Operation(
            summary = "Get active bookings by room ID",
            description = "Retrieves all active (non-cancelled, non-checked-out) bookings for a specific room"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Active bookings found"),
            @ApiResponse(responseCode = "404", description = "Room not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<BookingDTO>> getActiveBookingsByRoomId(
            @Parameter(description = "Room ID", required = true, example = "1")
            @PathVariable Long roomId) {
        List<BookingDTO> bookings = bookingService.getActiveBookingsByRoomId(roomId);
        return new ResponseEntity<>(bookings, HttpStatus.OK);
    }

    /**
     * Get bookings by status
     */
    @GetMapping("/status/{status}")
    @Operation(
            summary = "Get bookings by status",
            description = "Retrieves all bookings with a specific status"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Bookings found"),
            @ApiResponse(responseCode = "400", description = "Invalid status value"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<BookingDTO>> getBookingsByStatus(
            @Parameter(description = "Booking status", required = true, example = "CONFIRMED")
            @PathVariable Booking.BookingStatus status) {
        List<BookingDTO> bookings = bookingService.getBookingsByStatus(status);
        return new ResponseEntity<>(bookings, HttpStatus.OK);
    }

    /**
     * Check room availability
     */
    @GetMapping("/room/{roomId}/availability")
    @Operation(
            summary = "Check room availability for dates",
            description = "Checks if a room is available for the specified date range"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Availability check completed"),
            @ApiResponse(responseCode = "404", description = "Room not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Boolean> isRoomAvailable(
            @Parameter(description = "Room ID", required = true, example = "1")
            @PathVariable Long roomId,
            @Parameter(description = "Check-in date (YYYY-MM-DD)", required = true, example = "2026-05-20")
            @RequestParam LocalDate checkInDate,
            @Parameter(description = "Check-out date (YYYY-MM-DD)", required = true, example = "2026-05-23")
            @RequestParam LocalDate checkOutDate) {
        boolean available = bookingService.isRoomAvailable(roomId, checkInDate, checkOutDate);
        return new ResponseEntity<>(available, HttpStatus.OK);
    }

    /**
     * Update booking
     */
    @PutMapping("/{id}")
    @Operation(
            summary = "Update booking",
            description = "Updates an existing booking with the provided information. Only guest information can be updated."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking updated successfully"),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<BookingDTO> updateBooking(
            @Parameter(description = "Booking ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody BookingDTO bookingDTO) {
        BookingDTO updatedBooking = bookingService.updateBooking(id, bookingDTO);
        return new ResponseEntity<>(updatedBooking, HttpStatus.OK);
    }

    /**
     * Cancel booking
     */
    @PutMapping("/{id}/cancel")
    @Operation(
            summary = "Cancel booking",
            description = "Cancels an existing booking. The room becomes available for other bookings."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking cancelled successfully"),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "409", description = "Cannot cancel booking in current status"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<BookingDTO> cancelBooking(
            @Parameter(description = "Booking ID", required = true, example = "1")
            @PathVariable Long id) {
        BookingDTO cancelledBooking = bookingService.cancelBooking(id);
        return new ResponseEntity<>(cancelledBooking, HttpStatus.OK);
    }

    /**
     * Check in booking
     */
    @PutMapping("/{id}/check-in")
    @Operation(
            summary = "Check in booking",
            description = "Checks in a confirmed booking. The room becomes unavailable for other bookings."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking checked in successfully"),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "409", description = "Booking must be confirmed to check in"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<BookingDTO> checkInBooking(
            @Parameter(description = "Booking ID", required = true, example = "1")
            @PathVariable Long id) {
        BookingDTO checkedInBooking = bookingService.checkInBooking(id);
        return new ResponseEntity<>(checkedInBooking, HttpStatus.OK);
    }

    /**
     * Check out booking
     */
    @PutMapping("/{id}/check-out")
    @Operation(
            summary = "Check out booking",
            description = "Checks out a booking. The room becomes available for new bookings."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Booking checked out successfully"),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "409", description = "Booking must be checked in to check out"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<BookingDTO> checkOutBooking(
            @Parameter(description = "Booking ID", required = true, example = "1")
            @PathVariable Long id) {
        BookingDTO checkedOutBooking = bookingService.checkOutBooking(id);
        return new ResponseEntity<>(checkedOutBooking, HttpStatus.OK);
    }

    /**
     * Delete booking
     */
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete booking",
            description = "Deletes a booking by its ID. This operation cannot be undone."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Booking deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Booking not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Void> deleteBooking(
            @Parameter(description = "Booking ID", required = true, example = "1")
            @PathVariable Long id) {
        bookingService.deleteBooking(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
