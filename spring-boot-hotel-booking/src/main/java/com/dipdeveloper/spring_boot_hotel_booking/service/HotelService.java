package com.dipdeveloper.ai_spring_boot_hotel_booking.service;

import com.dipdeveloper.ai_spring_boot_hotel_booking.dto.HotelDTO;

import java.util.List;

/**
 * Service interface for Hotel operations
 */
public interface HotelService {

    /**
     * Create a new hotel
     */
    HotelDTO createHotel(HotelDTO hotelDTO);

    /**
     * Get hotel by id
     */
    HotelDTO getHotelById(Long id);

    /**
     * Get all hotels
     */
    List<HotelDTO> getAllHotels();

    /**
     * Get hotels by city
     */
    List<HotelDTO> getHotelsByCity(String city);

    /**
     * Get hotels by city and state
     */
    List<HotelDTO> getHotelsByCityAndState(String city, String state);

    /**
     * Get hotels with minimum rating
     */
    List<HotelDTO> getHotelsByMinRating(Double rating);

    /**
     * Update hotel
     */
    HotelDTO updateHotel(Long id, HotelDTO hotelDTO);

    /**
     * Delete hotel
     */
    void deleteHotel(Long id);
}

