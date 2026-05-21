package com.dipdeveloper.ai_spring_boot_hotel_booking.service.impl;

import com.dipdeveloper.ai_spring_boot_hotel_booking.dto.BookingDTO;
import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Booking;
import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Room;
import com.dipdeveloper.ai_spring_boot_hotel_booking.exception.BookingConflictException;
import com.dipdeveloper.ai_spring_boot_hotel_booking.exception.ResourceNotFoundException;
import com.dipdeveloper.ai_spring_boot_hotel_booking.repository.BookingRepository;
import com.dipdeveloper.ai_spring_boot_hotel_booking.repository.RoomRepository;
import com.dipdeveloper.ai_spring_boot_hotel_booking.service.BookingService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Service implementation for Booking operations
 */
@Service
@AllArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    @Override
    public BookingDTO createBooking(BookingDTO bookingDTO) {
        Room room = roomRepository.findById(bookingDTO.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + bookingDTO.getRoomId()));

        // Check if room is available for the requested dates
        if (!isRoomAvailable(bookingDTO.getRoomId(), bookingDTO.getCheckInDate(), bookingDTO.getCheckOutDate())) {
            throw new BookingConflictException("Room is not available for the selected dates");
        }

        // Validate check-out date is after check-in date
        if (bookingDTO.getCheckOutDate().isBefore(bookingDTO.getCheckInDate())) {
            throw new BookingConflictException("Check-out date must be after check-in date");
        }

        // Calculate total price
        long days = java.time.temporal.ChronoUnit.DAYS.between(
                bookingDTO.getCheckInDate(),
                bookingDTO.getCheckOutDate()
        );
        BigDecimal totalPrice = room.getPricePerNight().multiply(BigDecimal.valueOf(days));

        Booking booking = convertDTOToEntity(bookingDTO, room, totalPrice);
        Booking savedBooking = bookingRepository.save(booking);
        return convertEntityToDTO(savedBooking);
    }

    @Override
    @Transactional(readOnly = true)
    public BookingDTO getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
        return convertEntityToDTO(booking);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingDTO> getBookingsByGuestEmail(String email) {
        return bookingRepository.findByGuestEmail(email)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingDTO> getBookingsByGuestName(String name) {
        return bookingRepository.findByGuestName(name)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingDTO> getBookingsByRoomId(Long roomId) {
        roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + roomId));

        return bookingRepository.findByRoomId(roomId)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingDTO> getActiveBookingsByRoomId(Long roomId) {
        roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + roomId));

        return bookingRepository.findActiveBookingsByRoomId(roomId)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingDTO> getBookingsByStatus(Booking.BookingStatus status) {
        return bookingRepository.findByStatus(status)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isRoomAvailable(Long roomId, LocalDate checkInDate, LocalDate checkOutDate) {
        List<Booking> overlappingBookings = bookingRepository.findOverlappingBookings(
                roomId, checkInDate, checkOutDate
        );
        return overlappingBookings.isEmpty();
    }

    @Override
    public BookingDTO updateBooking(Long id, BookingDTO bookingDTO) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        if (bookingDTO.getGuestName() != null && !bookingDTO.getGuestName().isEmpty()) {
            booking.setGuestName(bookingDTO.getGuestName());
        }
        if (bookingDTO.getGuestEmail() != null && !bookingDTO.getGuestEmail().isEmpty()) {
            booking.setGuestEmail(bookingDTO.getGuestEmail());
        }
        if (bookingDTO.getGuestPhoneNumber() != null && !bookingDTO.getGuestPhoneNumber().isEmpty()) {
            booking.setGuestPhoneNumber(bookingDTO.getGuestPhoneNumber());
        }
        if (bookingDTO.getSpecialRequests() != null) {
            booking.setSpecialRequests(bookingDTO.getSpecialRequests());
        }

        Booking updatedBooking = bookingRepository.save(booking);
        return convertEntityToDTO(updatedBooking);
    }

    @Override
    public BookingDTO cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        Booking updatedBooking = bookingRepository.save(booking);
        return convertEntityToDTO(updatedBooking);
    }

    @Override
    public BookingDTO checkInBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        if (!booking.getStatus().equals(Booking.BookingStatus.CONFIRMED)) {
            throw new BookingConflictException("Only confirmed bookings can be checked in");
        }

        booking.setStatus(Booking.BookingStatus.CHECKED_IN);
        booking.getRoom().setAvailable(false);
        
        Booking updatedBooking = bookingRepository.save(booking);
        return convertEntityToDTO(updatedBooking);
    }

    @Override
    public BookingDTO checkOutBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        if (!booking.getStatus().equals(Booking.BookingStatus.CHECKED_IN)) {
            throw new BookingConflictException("Only checked-in bookings can be checked out");
        }

        booking.setStatus(Booking.BookingStatus.CHECKED_OUT);
        booking.getRoom().setAvailable(true);
        
        Booking updatedBooking = bookingRepository.save(booking);
        return convertEntityToDTO(updatedBooking);
    }

    @Override
    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
        bookingRepository.delete(booking);
    }

    /**
     * Convert Booking entity to DTO
     */
    private BookingDTO convertEntityToDTO(Booking booking) {
        return BookingDTO.builder()
                .id(booking.getId())
                .roomId(booking.getRoom().getId())
                .roomNumber(booking.getRoom().getRoomNumber())
                .guestName(booking.getGuestName())
                .guestEmail(booking.getGuestEmail())
                .guestPhoneNumber(booking.getGuestPhoneNumber())
                .checkInDate(booking.getCheckInDate())
                .checkOutDate(booking.getCheckOutDate())
                .totalPrice(booking.getTotalPrice())
                .status(booking.getStatus())
                .specialRequests(booking.getSpecialRequests())
                .createdAt(booking.getCreatedAt())
                .updatedAt(booking.getUpdatedAt())
                .build();
    }

    /**
     * Convert DTO to Booking entity
     */
    private Booking convertDTOToEntity(BookingDTO bookingDTO, Room room, BigDecimal totalPrice) {
        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setGuestName(bookingDTO.getGuestName());
        booking.setGuestEmail(bookingDTO.getGuestEmail());
        booking.setGuestPhoneNumber(bookingDTO.getGuestPhoneNumber());
        booking.setCheckInDate(bookingDTO.getCheckInDate());
        booking.setCheckOutDate(bookingDTO.getCheckOutDate());
        booking.setTotalPrice(totalPrice);
        booking.setSpecialRequests(bookingDTO.getSpecialRequests());
        booking.setStatus(Booking.BookingStatus.PENDING);
        return booking;
    }
}

