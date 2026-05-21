package com.dipdeveloper.ai_spring_boot_hotel_booking.service.impl;

import com.dipdeveloper.ai_spring_boot_hotel_booking.dto.RoomDTO;
import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Hotel;
import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Room;
import com.dipdeveloper.ai_spring_boot_hotel_booking.exception.ResourceNotFoundException;
import com.dipdeveloper.ai_spring_boot_hotel_booking.repository.HotelRepository;
import com.dipdeveloper.ai_spring_boot_hotel_booking.repository.RoomRepository;
import com.dipdeveloper.ai_spring_boot_hotel_booking.service.RoomService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Service implementation for Room operations
 */
@Service
@AllArgsConstructor
@Transactional
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;

    @Override
    public RoomDTO createRoom(RoomDTO roomDTO) {
        Hotel hotel = hotelRepository.findById(roomDTO.getHotelId())
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + roomDTO.getHotelId()));

        Room room = convertDTOToEntity(roomDTO, hotel);
        Room savedRoom = roomRepository.save(room);
        return convertEntityToDTO(savedRoom);
    }

    @Override
    @Transactional(readOnly = true)
    public RoomDTO getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));
        return convertEntityToDTO(room);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDTO> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDTO> getRoomsByHotelId(Long hotelId) {
        hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + hotelId));

        return roomRepository.findByHotelId(hotelId)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDTO> getAvailableRoomsByHotelId(Long hotelId) {
        hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + hotelId));

        return roomRepository.findByHotelIdAndAvailableTrue(hotelId)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDTO> getRoomsByHotelIdAndType(Long hotelId, Room.RoomType roomType) {
        hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + hotelId));

        return roomRepository.findByHotelIdAndRoomType(hotelId, roomType)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDTO> getAvailableRoomsByPriceRange(Long hotelId, BigDecimal minPrice, BigDecimal maxPrice) {
        hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + hotelId));

        return roomRepository.findAvailableRoomsByPriceRange(hotelId, minPrice, maxPrice)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDTO> getAvailableRoomsByCapacity(Long hotelId, Integer capacity) {
        hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + hotelId));

        return roomRepository.findAvailableRoomsByCapacity(hotelId, capacity)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    public RoomDTO updateRoom(Long id, RoomDTO roomDTO) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));

        if (roomDTO.getRoomNumber() != null && !roomDTO.getRoomNumber().isEmpty()) {
            room.setRoomNumber(roomDTO.getRoomNumber());
        }
        if (roomDTO.getRoomType() != null) {
            room.setRoomType(roomDTO.getRoomType());
        }
        if (roomDTO.getCapacity() != null) {
            room.setCapacity(roomDTO.getCapacity());
        }
        if (roomDTO.getPricePerNight() != null) {
            room.setPricePerNight(roomDTO.getPricePerNight());
        }
        if (roomDTO.getDescription() != null) {
            room.setDescription(roomDTO.getDescription());
        }
        if (roomDTO.getAvailable() != null) {
            room.setAvailable(roomDTO.getAvailable());
        }

        Room updatedRoom = roomRepository.save(room);
        return convertEntityToDTO(updatedRoom);
    }

    @Override
    public void deleteRoom(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));
        roomRepository.delete(room);
    }

    /**
     * Convert Room entity to DTO
     */
    private RoomDTO convertEntityToDTO(Room room) {
        return RoomDTO.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .roomType(room.getRoomType())
                .capacity(room.getCapacity())
                .pricePerNight(room.getPricePerNight())
                .description(room.getDescription())
                .available(room.getAvailable())
                .hotelId(room.getHotel().getId())
                .hotelName(room.getHotel().getName())
                .createdAt(room.getCreatedAt())
                .updatedAt(room.getUpdatedAt())
                .build();
    }

    /**
     * Convert DTO to Room entity
     */
    private Room convertDTOToEntity(RoomDTO roomDTO, Hotel hotel) {
        Room room = new Room();
        room.setRoomNumber(roomDTO.getRoomNumber());
        room.setRoomType(roomDTO.getRoomType());
        room.setCapacity(roomDTO.getCapacity());
        room.setPricePerNight(roomDTO.getPricePerNight());
        room.setDescription(roomDTO.getDescription());
        room.setAvailable(roomDTO.getAvailable() != null ? roomDTO.getAvailable() : true);
        room.setHotel(hotel);
        return room;
    }
}

