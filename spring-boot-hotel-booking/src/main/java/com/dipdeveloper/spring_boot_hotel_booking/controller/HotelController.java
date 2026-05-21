package com.dipdeveloper.ai_spring_boot_hotel_booking.controller;

import com.dipdeveloper.ai_spring_boot_hotel_booking.dto.HotelDTO;
import com.dipdeveloper.ai_spring_boot_hotel_booking.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Hotel operations
 */
@RestController
@RequestMapping("/api/v1/hotels")
@AllArgsConstructor
@Tag(name = "Hotel Management", description = "APIs for managing hotels, including creation, retrieval, and search operations")
public class HotelController {

    private final HotelService hotelService;

    /**
     * Create a new hotel
     */
    @PostMapping
    @Operation(
            summary = "Create a new hotel",
            description = "Creates a new hotel with the provided information. All required fields must be provided."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Hotel created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<HotelDTO> createHotel(@RequestBody HotelDTO hotelDTO) {
        HotelDTO createdHotel = hotelService.createHotel(hotelDTO);
        return new ResponseEntity<>(createdHotel, HttpStatus.CREATED);
    }

    /**
     * Get hotel by id
     */
    @GetMapping("/{id}")
    @Operation(
            summary = "Get hotel by ID",
            description = "Retrieves a specific hotel by its unique identifier"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hotel found"),
            @ApiResponse(responseCode = "404", description = "Hotel not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<HotelDTO> getHotelById(
            @Parameter(description = "Hotel ID", required = true, example = "1")
            @PathVariable Long id) {
        HotelDTO hotel = hotelService.getHotelById(id);
        return new ResponseEntity<>(hotel, HttpStatus.OK);
    }

    /**
     * Get all hotels
     */
    @GetMapping
    @Operation(
            summary = "Get all hotels",
            description = "Retrieves a list of all hotels in the system"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hotels retrieved successfully"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<HotelDTO>> getAllHotels() {
        List<HotelDTO> hotels = hotelService.getAllHotels();
        return new ResponseEntity<>(hotels, HttpStatus.OK);
    }

    /**
     * Get hotels by city
     */
    @GetMapping("/city/{city}")
    @Operation(
            summary = "Get hotels by city",
            description = "Retrieves all hotels located in the specified city"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hotels found"),
            @ApiResponse(responseCode = "404", description = "No hotels found in the specified city"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<HotelDTO>> getHotelsByCity(
            @Parameter(description = "City name", required = true, example = "New York")
            @PathVariable String city) {
        List<HotelDTO> hotels = hotelService.getHotelsByCity(city);
        return new ResponseEntity<>(hotels, HttpStatus.OK);
    }

    /**
     * Get hotels by city and state
     */
    @GetMapping("/location/{city}/{state}")
    @Operation(
            summary = "Get hotels by city and state",
            description = "Retrieves all hotels located in the specified city and state"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hotels found"),
            @ApiResponse(responseCode = "404", description = "No hotels found in the specified location"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<HotelDTO>> getHotelsByCityAndState(
            @Parameter(description = "City name", required = true, example = "New York")
            @PathVariable String city,
            @Parameter(description = "State code", required = true, example = "NY")
            @PathVariable String state) {
        List<HotelDTO> hotels = hotelService.getHotelsByCityAndState(city, state);
        return new ResponseEntity<>(hotels, HttpStatus.OK);
    }

    /**
     * Get hotels with minimum rating
     */
    @GetMapping("/rating/{rating}")
    @Operation(
            summary = "Get hotels by minimum rating",
            description = "Retrieves all hotels with a rating equal to or greater than the specified value"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hotels found"),
            @ApiResponse(responseCode = "404", description = "No hotels found with the specified rating"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<HotelDTO>> getHotelsByMinRating(
            @Parameter(description = "Minimum rating value (0.0 - 5.0)", required = true, example = "4.0")
            @PathVariable Double rating) {
        List<HotelDTO> hotels = hotelService.getHotelsByMinRating(rating);
        return new ResponseEntity<>(hotels, HttpStatus.OK);
    }

    /**
     * Update hotel
     */
    @PutMapping("/{id}")
    @Operation(
            summary = "Update hotel",
            description = "Updates an existing hotel with the provided information. Only provided fields will be updated."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hotel updated successfully"),
            @ApiResponse(responseCode = "404", description = "Hotel not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<HotelDTO> updateHotel(
            @Parameter(description = "Hotel ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody HotelDTO hotelDTO) {
        HotelDTO updatedHotel = hotelService.updateHotel(id, hotelDTO);
        return new ResponseEntity<>(updatedHotel, HttpStatus.OK);
    }

    /**
     * Delete hotel
     */
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete hotel",
            description = "Deletes a hotel by its ID. This operation cannot be undone."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Hotel deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Hotel not found"),
            @ApiResponse(responseCode = "409", description = "Cannot delete hotel with existing rooms/bookings"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Void> deleteHotel(
            @Parameter(description = "Hotel ID", required = true, example = "1")
            @PathVariable Long id) {
        hotelService.deleteHotel(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
