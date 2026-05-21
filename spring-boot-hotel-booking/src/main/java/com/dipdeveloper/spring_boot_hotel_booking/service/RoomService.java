package com.dipdeveloper.ai_spring_boot_hotel_booking.service;

import com.dipdeveloper.ai_spring_boot_hotel_booking.dto.RoomDTO;
import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Room;

import java.math.BigDecimal;
import java.util.List;

/**
 * Service interface for Room operations
 */
public interface RoomService {

    /**
     * Create a new room
     */
    RoomDTO createRoom(RoomDTO roomDTO);

    /**
     * Get room by id
     */
    RoomDTO getRoomById(Long id);

    /**
     * Get all rooms
     */
    List<RoomDTO> getAllRooms();

    /**
     * Get rooms by hotel id
     */
    List<RoomDTO> getRoomsByHotelId(Long hotelId);

    /**
     * Get available rooms by hotel id
     */
    List<RoomDTO> getAvailableRoomsByHotelId(Long hotelId);

    /**
     * Get rooms by hotel id and room type
     */
    List<RoomDTO> getRoomsByHotelIdAndType(Long hotelId, Room.RoomType roomType);

    /**
     * Get available rooms within price range
     */
    List<RoomDTO> getAvailableRoomsByPriceRange(Long hotelId, BigDecimal minPrice, BigDecimal maxPrice);

    /**
     * Get available rooms by capacity
     */
    List<RoomDTO> getAvailableRoomsByCapacity(Long hotelId, Integer capacity);

    /**
     * Update room
     */
    RoomDTO updateRoom(Long id, RoomDTO roomDTO);

    /**
     * Delete room
     */
    void deleteRoom(Long id);
}

