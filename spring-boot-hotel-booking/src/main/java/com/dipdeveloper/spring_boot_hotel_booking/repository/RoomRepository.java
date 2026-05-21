package com.dipdeveloper.ai_spring_boot_hotel_booking.repository;

import com.dipdeveloper.ai_spring_boot_hotel_booking.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Room entity
 */
@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    /**
     * Find room by room number and hotel id
     */
    Optional<Room> findByRoomNumberAndHotelId(String roomNumber, Long hotelId);

    /**
     * Find all rooms by hotel id
     */
    List<Room> findByHotelId(Long hotelId);

    /**
     * Find all available rooms by hotel id
     */
    List<Room> findByHotelIdAndAvailableTrue(Long hotelId);

    /**
     * Find all rooms by hotel id and room type
     */
    List<Room> findByHotelIdAndRoomType(Long hotelId, Room.RoomType roomType);

    /**
     * Find available rooms within price range for a hotel
     */
    @Query("SELECT r FROM Room r WHERE r.hotel.id = :hotelId AND r.available = true " +
            "AND r.pricePerNight BETWEEN :minPrice AND :maxPrice")
    List<Room> findAvailableRoomsByPriceRange(
            @Param("hotelId") Long hotelId,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice
    );

    /**
     * Find available rooms by capacity
     */
    @Query("SELECT r FROM Room r WHERE r.hotel.id = :hotelId AND r.available = true " +
            "AND r.capacity >= :capacity")
    List<Room> findAvailableRoomsByCapacity(
            @Param("hotelId") Long hotelId,
            @Param("capacity") Integer capacity
    );

    /**
     * Count available rooms in a hotel
     */
    long countByHotelIdAndAvailableTrue(Long hotelId);
}

