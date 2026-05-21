package com.dipdeveloper.ai_spring_boot_hotel_booking.controller;

import com.dipdeveloper.ai_spring_boot_hotel_booking.dto.RoomDTO;
import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Room;
import com.dipdeveloper.ai_spring_boot_hotel_booking.service.RoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * REST Controller for Room operations
 */
@RestController
@RequestMapping("/api/v1/rooms")
@AllArgsConstructor
@Tag(name = "Room Management", description = "APIs for managing hotel rooms, including availability, pricing, and room types")
public class RoomController {

    private final RoomService roomService;

    /**
     * Create a new room
     */
    @PostMapping
    @Operation(
            summary = "Create a new room",
            description = "Creates a new room for a specific hotel with the provided information"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Room created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "Hotel not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<RoomDTO> createRoom(@RequestBody RoomDTO roomDTO) {
        RoomDTO createdRoom = roomService.createRoom(roomDTO);
        return new ResponseEntity<>(createdRoom, HttpStatus.CREATED);
    }

    /**
     * Get room by id
     */
    @GetMapping("/{id}")
    @Operation(
            summary = "Get room by ID",
            description = "Retrieves a specific room by its unique identifier"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Room found"),
            @ApiResponse(responseCode = "404", description = "Room not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<RoomDTO> getRoomById(
            @Parameter(description = "Room ID", required = true, example = "1")
            @PathVariable Long id) {
        RoomDTO room = roomService.getRoomById(id);
        return new ResponseEntity<>(room, HttpStatus.OK);
    }

    /**
     * Get all rooms
     */
    @GetMapping
    @Operation(
            summary = "Get all rooms",
            description = "Retrieves a list of all rooms across all hotels"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rooms retrieved successfully"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<RoomDTO>> getAllRooms() {
        List<RoomDTO> rooms = roomService.getAllRooms();
        return new ResponseEntity<>(rooms, HttpStatus.OK);
    }

    /**
     * Get rooms by hotel id
     */
    @GetMapping("/hotel/{hotelId}")
    @Operation(
            summary = "Get rooms by hotel ID",
            description = "Retrieves all rooms belonging to a specific hotel"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rooms found"),
            @ApiResponse(responseCode = "404", description = "Hotel not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<RoomDTO>> getRoomsByHotelId(
            @Parameter(description = "Hotel ID", required = true, example = "1")
            @PathVariable Long hotelId) {
        List<RoomDTO> rooms = roomService.getRoomsByHotelId(hotelId);
        return new ResponseEntity<>(rooms, HttpStatus.OK);
    }

    /**
     * Get available rooms by hotel id
     */
    @GetMapping("/hotel/{hotelId}/available")
    @Operation(
            summary = "Get available rooms by hotel ID",
            description = "Retrieves all currently available rooms for a specific hotel"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Available rooms found"),
            @ApiResponse(responseCode = "404", description = "Hotel not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<RoomDTO>> getAvailableRoomsByHotelId(
            @Parameter(description = "Hotel ID", required = true, example = "1")
            @PathVariable Long hotelId) {
        List<RoomDTO> rooms = roomService.getAvailableRoomsByHotelId(hotelId);
        return new ResponseEntity<>(rooms, HttpStatus.OK);
    }

    /**
     * Get rooms by hotel id and room type
     */
    @GetMapping("/hotel/{hotelId}/type/{roomType}")
    @Operation(
            summary = "Get rooms by hotel ID and room type",
            description = "Retrieves rooms of a specific type from a particular hotel"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rooms found"),
            @ApiResponse(responseCode = "404", description = "Hotel not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<RoomDTO>> getRoomsByHotelIdAndType(
            @Parameter(description = "Hotel ID", required = true, example = "1")
            @PathVariable Long hotelId,
            @Parameter(description = "Room type", required = true, example = "DOUBLE")
            @PathVariable Room.RoomType roomType) {
        List<RoomDTO> rooms = roomService.getRoomsByHotelIdAndType(hotelId, roomType);
        return new ResponseEntity<>(rooms, HttpStatus.OK);
    }

    /**
     * Get available rooms within price range
     */
    @GetMapping("/hotel/{hotelId}/price-range")
    @Operation(
            summary = "Get available rooms within price range",
            description = "Retrieves available rooms within a specified price range for a hotel"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rooms found within price range"),
            @ApiResponse(responseCode = "404", description = "Hotel not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<RoomDTO>> getAvailableRoomsByPriceRange(
            @Parameter(description = "Hotel ID", required = true, example = "1")
            @PathVariable Long hotelId,
            @Parameter(description = "Minimum price per night", required = true, example = "100.00")
            @RequestParam BigDecimal minPrice,
            @Parameter(description = "Maximum price per night", required = true, example = "300.00")
            @RequestParam BigDecimal maxPrice) {
        List<RoomDTO> rooms = roomService.getAvailableRoomsByPriceRange(hotelId, minPrice, maxPrice);
        return new ResponseEntity<>(rooms, HttpStatus.OK);
    }

    /**
     * Get available rooms by capacity
     */
    @GetMapping("/hotel/{hotelId}/capacity/{capacity}")
    @Operation(
            summary = "Get available rooms by capacity",
            description = "Retrieves available rooms that can accommodate the specified number of guests"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rooms found with specified capacity"),
            @ApiResponse(responseCode = "404", description = "Hotel not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<RoomDTO>> getAvailableRoomsByCapacity(
            @Parameter(description = "Hotel ID", required = true, example = "1")
            @PathVariable Long hotelId,
            @Parameter(description = "Minimum guest capacity", required = true, example = "2")
            @PathVariable Integer capacity) {
        List<RoomDTO> rooms = roomService.getAvailableRoomsByCapacity(hotelId, capacity);
        return new ResponseEntity<>(rooms, HttpStatus.OK);
    }

    /**
     * Update room
     */
    @PutMapping("/{id}")
    @Operation(
            summary = "Update room",
            description = "Updates an existing room with the provided information. Only provided fields will be updated."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Room updated successfully"),
            @ApiResponse(responseCode = "404", description = "Room not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<RoomDTO> updateRoom(
            @Parameter(description = "Room ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody RoomDTO roomDTO) {
        RoomDTO updatedRoom = roomService.updateRoom(id, roomDTO);
        return new ResponseEntity<>(updatedRoom, HttpStatus.OK);
    }

    /**
     * Delete room
     */
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete room",
            description = "Deletes a room by its ID. This operation cannot be undone."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Room deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Room not found"),
            @ApiResponse(responseCode = "409", description = "Cannot delete room with existing bookings"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Void> deleteRoom(
            @Parameter(description = "Room ID", required = true, example = "1")
            @PathVariable Long id) {
        roomService.deleteRoom(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
