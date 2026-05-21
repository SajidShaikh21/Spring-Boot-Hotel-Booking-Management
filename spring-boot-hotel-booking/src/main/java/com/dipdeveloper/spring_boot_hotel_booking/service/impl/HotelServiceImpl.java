package com.dipdeveloper.ai_spring_boot_hotel_booking.service.impl;

import com.dipdeveloper.ai_spring_boot_hotel_booking.dto.HotelDTO;
import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Hotel;
import com.dipdeveloper.ai_spring_boot_hotel_booking.exception.ResourceNotFoundException;
import com.dipdeveloper.ai_spring_boot_hotel_booking.repository.HotelRepository;
import com.dipdeveloper.ai_spring_boot_hotel_booking.service.HotelService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service implementation for Hotel operations
 */
@Service
@AllArgsConstructor
@Transactional
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;

    @Override
    public HotelDTO createHotel(HotelDTO hotelDTO) {
        Hotel hotel = convertDTOToEntity(hotelDTO);
        Hotel savedHotel = hotelRepository.save(hotel);
        return convertEntityToDTO(savedHotel);
    }

    @Override
    @Transactional(readOnly = true)
    public HotelDTO getHotelById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + id));
        return convertEntityToDTO(hotel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HotelDTO> getAllHotels() {
        return hotelRepository.findAll()
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<HotelDTO> getHotelsByCity(String city) {
        return hotelRepository.findByCity(city)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<HotelDTO> getHotelsByCityAndState(String city, String state) {
        return hotelRepository.findByCityAndState(city, state)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<HotelDTO> getHotelsByMinRating(Double rating) {
        return hotelRepository.findByMinRating(rating)
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
    }

    @Override
    public HotelDTO updateHotel(Long id, HotelDTO hotelDTO) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + id));

        if (hotelDTO.getName() != null && !hotelDTO.getName().isEmpty()) {
            hotel.setName(hotelDTO.getName());
        }
        if (hotelDTO.getDescription() != null) {
            hotel.setDescription(hotelDTO.getDescription());
        }
        if (hotelDTO.getAddress() != null && !hotelDTO.getAddress().isEmpty()) {
            hotel.setAddress(hotelDTO.getAddress());
        }
        if (hotelDTO.getCity() != null && !hotelDTO.getCity().isEmpty()) {
            hotel.setCity(hotelDTO.getCity());
        }
        if (hotelDTO.getState() != null && !hotelDTO.getState().isEmpty()) {
            hotel.setState(hotelDTO.getState());
        }
        if (hotelDTO.getZipCode() != null && !hotelDTO.getZipCode().isEmpty()) {
            hotel.setZipCode(hotelDTO.getZipCode());
        }
        if (hotelDTO.getPhoneNumber() != null && !hotelDTO.getPhoneNumber().isEmpty()) {
            hotel.setPhoneNumber(hotelDTO.getPhoneNumber());
        }
        if (hotelDTO.getRating() != null) {
            hotel.setRating(hotelDTO.getRating());
        }

        Hotel updatedHotel = hotelRepository.save(hotel);
        return convertEntityToDTO(updatedHotel);
    }

    @Override
    public void deleteHotel(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + id));
        hotelRepository.delete(hotel);
    }

    /**
     * Convert Hotel entity to DTO
     */
    private HotelDTO convertEntityToDTO(Hotel hotel) {
        return HotelDTO.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .description(hotel.getDescription())
                .address(hotel.getAddress())
                .city(hotel.getCity())
                .state(hotel.getState())
                .zipCode(hotel.getZipCode())
                .phoneNumber(hotel.getPhoneNumber())
                .email(hotel.getEmail())
                .rating(hotel.getRating())
                .createdAt(hotel.getCreatedAt())
                .updatedAt(hotel.getUpdatedAt())
                .build();
    }

    /**
     * Convert DTO to Hotel entity
     */
    private Hotel convertDTOToEntity(HotelDTO hotelDTO) {
        Hotel hotel = new Hotel();
        hotel.setName(hotelDTO.getName());
        hotel.setDescription(hotelDTO.getDescription());
        hotel.setAddress(hotelDTO.getAddress());
        hotel.setCity(hotelDTO.getCity());
        hotel.setState(hotelDTO.getState());
        hotel.setZipCode(hotelDTO.getZipCode());
        hotel.setPhoneNumber(hotelDTO.getPhoneNumber());
        hotel.setEmail(hotelDTO.getEmail());
        hotel.setRating(hotelDTO.getRating());
        return hotel;
    }
}

