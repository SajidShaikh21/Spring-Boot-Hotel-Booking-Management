package com.dipdeveloper.ai_spring_boot_hotel_booking.repository;

import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Hotel entity
 */
@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    /**
     * Find hotel by name
     */
    Optional<Hotel> findByName(String name);

    /**
     * Find all hotels by city
     */
    List<Hotel> findByCity(String city);

    /**
     * Find all hotels by city and state
     */
    List<Hotel> findByCityAndState(String city, String state);

    /**
     * Find hotels with rating greater than or equal to
     */
    @Query("SELECT h FROM Hotel h WHERE h.rating >= :rating ORDER BY h.rating DESC")
    List<Hotel> findByMinRating(@Param("rating") Double rating);

    /**
     * Check if hotel exists by email
     */
    boolean existsByEmail(String email);
}

