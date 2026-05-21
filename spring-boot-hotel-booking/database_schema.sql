-- Hotel Booking System - Database Schema and Sample Data
-- This script creates the database schema and inserts sample data for testing

-- Create database
CREATE DATABASE IF NOT EXISTS hotel_booking_db;
USE hotel_booking_db;

-- Drop existing tables if they exist
DROP TABLE IF EXISTS bookings;
DROP TABLE IF EXISTS rooms;
DROP TABLE IF EXISTS hotels;

-- Create hotels table
CREATE TABLE hotels (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    description TEXT NOT NULL,
    address VARCHAR(255) NOT NULL,
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    zip_code VARCHAR(20) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    rating DOUBLE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_city (city),
    INDEX idx_state (state),
    INDEX idx_rating (rating)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create rooms table
CREATE TABLE rooms (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(50) NOT NULL,
    room_type VARCHAR(50) NOT NULL,
    capacity INT NOT NULL,
    price_per_night DECIMAL(10, 2) NOT NULL,
    description TEXT NOT NULL,
    available BOOLEAN DEFAULT TRUE,
    hotel_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (hotel_id) REFERENCES hotels(id) ON DELETE CASCADE,
    UNIQUE KEY unique_room_per_hotel (room_number, hotel_id),
    INDEX idx_hotel_id (hotel_id),
    INDEX idx_available (available),
    INDEX idx_room_type (room_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create bookings table
CREATE TABLE bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_id BIGINT NOT NULL,
    guest_name VARCHAR(255) NOT NULL,
    guest_email VARCHAR(255) NOT NULL,
    guest_phone_number VARCHAR(20) NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    total_price DECIMAL(10, 2) NOT NULL,
    status VARCHAR(50) NOT NULL,
    special_requests TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE,
    INDEX idx_room_id (room_id),
    INDEX idx_guest_email (guest_email),
    INDEX idx_guest_name (guest_name),
    INDEX idx_status (status),
    INDEX idx_check_in_date (check_in_date),
    INDEX idx_check_out_date (check_out_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ==================== SAMPLE DATA ====================

-- Insert sample hotels
INSERT INTO hotels (name, description, address, city, state, zip_code, phone_number, email, rating) VALUES
('Grand Plaza Hotel', 'Luxury 5-star hotel in the heart of the city', '123 Main Street', 'New York', 'NY', '10001', '212-555-0100', 'contact@grandplaza.com', 4.8),
('Sunset Resort', 'Beachfront resort with water sports facilities', '456 Beach Road', 'Miami', 'FL', '33139', '305-555-0200', 'info@sunsetresort.com', 4.6),
('Mountain View Inn', 'Cozy mountain lodge with hiking trails', '789 Peak Lane', 'Denver', 'CO', '80202', '720-555-0300', 'reservations@mountainview.com', 4.4),
('Downtown Business Hotel', 'Modern hotel for business travelers', '321 Commerce Street', 'Chicago', 'IL', '60603', '312-555-0400', 'business@downtownhotel.com', 4.2),
('Riverside Boutique', 'Charming boutique hotel near the river', '654 River Drive', 'Austin', 'TX', '78701', '512-555-0500', 'hello@riversideboutique.com', 4.5);

-- Insert sample rooms
INSERT INTO rooms (room_number, room_type, capacity, price_per_night, description, available, hotel_id) VALUES
-- Grand Plaza Hotel (ID: 1)
('101', 'SINGLE', 1, 120.00, 'Single room with queen bed and city view', TRUE, 1),
('102', 'DOUBLE', 2, 180.00, 'Double room with king bed and bathroom', TRUE, 1),
('103', 'SUITE', 4, 350.00, 'Luxury suite with living area and bedroom', TRUE, 1),
('104', 'DELUXE', 2, 250.00, 'Deluxe room with premium amenities', FALSE, 1),
('105', 'PENTHOUSE', 6, 800.00, 'Penthouse with panoramic city views', TRUE, 1),

-- Sunset Resort (ID: 2)
('201', 'SINGLE', 1, 100.00, 'Single room with ocean view', TRUE, 2),
('202', 'DOUBLE', 2, 160.00, 'Double room with beach access', TRUE, 2),
('203', 'SUITE', 4, 320.00, 'Beach suite with private balcony', TRUE, 2),
('204', 'DELUXE', 2, 220.00, 'Deluxe beachfront room', TRUE, 2),

-- Mountain View Inn (ID: 3)
('301', 'SINGLE', 1, 80.00, 'Single room with mountain view', TRUE, 3),
('302', 'DOUBLE', 2, 130.00, 'Double room with fireplace', TRUE, 3),
('303', 'SUITE', 4, 280.00, 'Mountain suite with hot tub', FALSE, 3),

-- Downtown Business Hotel (ID: 4)
('401', 'SINGLE', 1, 110.00, 'Single business room with desk', TRUE, 4),
('402', 'DOUBLE', 2, 170.00, 'Double business room with meeting area', TRUE, 4),

-- Riverside Boutique (ID: 5)
('501', 'SINGLE', 1, 95.00, 'Cozy single room', TRUE, 5),
('502', 'DOUBLE', 2, 150.00, 'Double room with river view', TRUE, 5),
('503', 'SUITE', 4, 300.00, 'Boutique suite with vintage decor', TRUE, 5);

-- Insert sample bookings
INSERT INTO bookings (room_id, guest_name, guest_email, guest_phone_number, check_in_date, check_out_date, total_price, status, special_requests) VALUES
-- Confirmed booking at Grand Plaza
(1, 'John Smith', 'john.smith@email.com', '212-555-1001', '2026-05-10', '2026-05-13', 360.00, 'CONFIRMED', 'Early check-in requested'),
-- Pending booking at Sunset Resort
(6, 'Jane Doe', 'jane.doe@email.com', '305-555-1002', '2026-05-15', '2026-05-18', 300.00, 'PENDING', 'Wheelchair accessible room needed'),
-- Checked in booking at Mountain View Inn
(9, 'Robert Johnson', 'robert.j@email.com', '720-555-1003', '2026-05-05', '2026-05-07', 160.00, 'CHECKED_IN', NULL),
-- Cancelled booking at Downtown Business Hotel
(14, 'Sarah Williams', 'sarah.w@email.com', '312-555-1004', '2026-05-12', '2026-05-14', 340.00, 'CANCELLED', 'Cancelled for personal reasons'),
-- Checked out booking at Riverside Boutique
(17, 'Michael Brown', 'michael.b@email.com', '512-555-1005', '2026-04-28', '2026-05-01', 450.00, 'CHECKED_OUT', NULL);

-- ==================== USEFUL QUERIES ====================

-- View all hotels with room count
-- SELECT h.*, COUNT(r.id) as room_count FROM hotels h LEFT JOIN rooms r ON h.id = r.hotel_id GROUP BY h.id;

-- View available rooms for a hotel
-- SELECT * FROM rooms WHERE hotel_id = 1 AND available = TRUE;

-- View bookings between dates
-- SELECT * FROM bookings WHERE check_in_date >= '2026-05-01' AND check_out_date <= '2026-05-31';

-- View guest booking history
-- SELECT * FROM bookings WHERE guest_email = 'john.smith@email.com' ORDER BY created_at DESC;

-- View room occupancy rate
-- SELECT r.id, r.room_number, COUNT(b.id) as booking_count FROM rooms r LEFT JOIN bookings b ON r.id = b.room_id GROUP BY r.id;

