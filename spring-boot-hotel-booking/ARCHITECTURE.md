# Hotel Booking System - Spring Boot 4 Architecture

## Project Overview

This is a comprehensive Spring Boot 4 application that implements a layered architecture for managing hotel bookings. The system allows users to search for hotels, view available rooms, and make bookings.

## Architecture Overview

### Layered Architecture Pattern

```
┌─────────────────────────────┐
│    REST Controllers         │ (Presentation Layer)
├─────────────────────────────┤
│    Service Interfaces       │ (Business Logic Layer)
│  & Implementations          │
├─────────────────────────────┤
│    Repository Interfaces    │ (Data Access Layer)
│  (Spring Data JPA)          │
├─────────────────────────────┤
│    Entity Classes           │ (Domain Model Layer)
│  (ORM Mapping)              │
├─────────────────────────────┤
│    MySQL Database           │ (Data Layer)
└─────────────────────────────┘
```

## Project Structure

```
src/main/java/com/dipdeveloper/ai_spring_boot_hotel_booking/
│
├── entity/                    # JPA Entity Classes
│   ├── Hotel.java            # Hotel entity with relationships
│   ├── Room.java             # Room entity with room types enum
│   └── Booking.java          # Booking entity with booking status enum
│
├── dto/                       # Data Transfer Objects
│   ├── HotelDTO.java         # Hotel DTO for API responses
│   ├── RoomDTO.java          # Room DTO for API responses
│   └── BookingDTO.java       # Booking DTO for API responses
│
├── repository/               # Spring Data JPA Repositories
│   ├── HotelRepository.java  # Hotel CRUD & custom queries
│   ├── RoomRepository.java   # Room CRUD & availability queries
│   └── BookingRepository.java# Booking CRUD & overlap queries
│
├── service/                  # Business Logic Layer
│   ├── HotelService.java     # Hotel service interface
│   ├── RoomService.java      # Room service interface
│   ├── BookingService.java   # Booking service interface
│   └── impl/                 # Service implementations
│       ├── HotelServiceImpl.java
│       ├── RoomServiceImpl.java
│       └── BookingServiceImpl.java
│
├── controller/               # REST API Controllers
│   ├── HotelController.java  # Hotel REST endpoints
│   ├── RoomController.java   # Room REST endpoints
│   └── BookingController.java# Booking REST endpoints
│
├── exception/                # Exception Handling
│   ├── ResourceNotFoundException.java
│   ├── BookingConflictException.java
│   ├── ErrorResponse.java
│   └── GlobalExceptionHandler.java
│
└── AiSpringBootHotelBookingApplication.java # Main Application
```

## Entities and Relationships

### 1. Hotel Entity
- **Fields**: id, name, description, address, city, state, zipCode, phoneNumber, email, rating, createdAt, updatedAt
- **Relations**: One-to-Many with Room
- **Validations**: Non-null, unique name/email, positive rating

### 2. Room Entity
- **Fields**: id, roomNumber, roomType (ENUM), capacity, pricePerNight, description, available, hotelId, createdAt, updatedAt
- **Relations**: Many-to-One with Hotel, One-to-Many with Booking
- **Enums**: SINGLE, DOUBLE, SUITE, DELUXE, PENTHOUSE
- **Validations**: Positive capacity and price, non-null hotel reference

### 3. Booking Entity
- **Fields**: id, roomId, guestName, guestEmail, guestPhoneNumber, checkInDate, checkOutDate, totalPrice, status (ENUM), specialRequests, createdAt, updatedAt
- **Relations**: Many-to-One with Room
- **Enums**: PENDING, CONFIRMED, CHECKED_IN, CHECKED_OUT, CANCELLED
- **Validations**: Valid email, non-null dates

## API Endpoints

### Hotel Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/v1/hotels | Create a new hotel |
| GET | /api/v1/hotels | Get all hotels |
| GET | /api/v1/hotels/{id} | Get hotel by ID |
| GET | /api/v1/hotels/city/{city} | Get hotels by city |
| GET | /api/v1/hotels/location/{city}/{state} | Get hotels by city and state |
| GET | /api/v1/hotels/rating/{rating} | Get hotels with min rating |
| PUT | /api/v1/hotels/{id} | Update hotel |
| DELETE | /api/v1/hotels/{id} | Delete hotel |

### Room Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/v1/rooms | Create a new room |
| GET | /api/v1/rooms | Get all rooms |
| GET | /api/v1/rooms/{id} | Get room by ID |
| GET | /api/v1/rooms/hotel/{hotelId} | Get rooms by hotel |
| GET | /api/v1/rooms/hotel/{hotelId}/available | Get available rooms |
| GET | /api/v1/rooms/hotel/{hotelId}/type/{type} | Get rooms by type |
| GET | /api/v1/rooms/hotel/{hotelId}/price-range | Get rooms in price range |
| GET | /api/v1/rooms/hotel/{hotelId}/capacity/{capacity} | Get rooms by capacity |
| PUT | /api/v1/rooms/{id} | Update room |
| DELETE | /api/v1/rooms/{id} | Delete room |

### Booking Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/v1/bookings | Create a new booking |
| GET | /api/v1/bookings | Get all bookings |
| GET | /api/v1/bookings/{id} | Get booking by ID |
| GET | /api/v1/bookings/guest/email/{email} | Get bookings by email |
| GET | /api/v1/bookings/guest/name/{name} | Get bookings by name |
| GET | /api/v1/bookings/room/{roomId} | Get bookings by room |
| GET | /api/v1/bookings/room/{roomId}/active | Get active bookings for room |
| GET | /api/v1/bookings/status/{status} | Get bookings by status |
| GET | /api/v1/bookings/room/{roomId}/availability | Check room availability |
| PUT | /api/v1/bookings/{id} | Update booking |
| PUT | /api/v1/bookings/{id}/cancel | Cancel booking |
| PUT | /api/v1/bookings/{id}/check-in | Check in booking |
| PUT | /api/v1/bookings/{id}/check-out | Check out booking |
| DELETE | /api/v1/bookings/{id} | Delete booking |

## Technology Stack

- **Framework**: Spring Boot 4.0.6
- **Java Version**: Java 17
- **Database**: MySQL 8.0+
- **ORM**: Spring Data JPA with Hibernate
- **Build Tool**: Maven
- **API Documentation**: SpringDoc OpenAPI (Swagger UI)
- **Validation**: Spring Validation
- **Lombok**: For reducing boilerplate code

## Dependencies

```xml
- spring-boot-starter-web: RESTful API support
- spring-boot-starter-data-jpa: JPA and Hibernate support
- spring-boot-starter-validation: Bean validation support
- mysql-connector-j: MySQL JDBC driver
- lombok: Annotation-based code generation
- springdoc-openapi-starter-webmvc-ui: Swagger UI documentation
```

## Key Features

### 1. Business Logic
- Automatic total price calculation based on number of nights
- Room availability checking with overlap detection
- Booking status management (Pending → Confirmed → Checked In/Out)
- Guest information validation

### 2. Data Persistence
- JPA entity lifecycle callbacks (@PrePersist, @PreUpdate)
- Cascade operations for maintaining referential integrity
- Custom JPQL queries for complex searches
- Lazy loading to optimize database queries

### 3. Exception Handling
- Global exception handler with @RestControllerAdvice
- Custom exceptions for specific error scenarios
- Structured error responses with timestamps and request paths
- Proper HTTP status codes (404, 409, 500, etc.)

### 4. API Documentation
- Swagger UI auto-generated from OpenAPI 3.0 annotations
- Operation descriptions and tag organization
- Request/response schemas automatically documented

## Database Configuration

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hotel_booking_db
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

## Setup Instructions

### 1. Create MySQL Database
```sql
CREATE DATABASE hotel_booking_db;
USE hotel_booking_db;
```

### 2. Build the Project
```bash
./mvnw clean build
```

### 3. Run the Application
```bash
./mvnw spring-boot:run
```

### 4. Access the APIs
- Swagger UI: http://localhost:8080/swagger-ui.html
- API Docs: http://localhost:8080/api-docs

## Transaction Management

All service methods use @Transactional annotation:
- Write operations: `@Transactional` (default)
- Read operations: `@Transactional(readOnly = true)` for optimization

## Validation

### Entity Level Validations
- Jakarta Validation (JSR 380) annotations
- Custom validation logic in services
- Cascade validation for related entities

## Best Practices Implemented

1. **Separation of Concerns**: Clear separation between controller, service, and repository layers
2. **DTO Pattern**: DTOs for API communication separate from entity models
3. **Spring Data JPA**: Custom query methods and JPQL for data access
4. **Exception Handling**: Centralized exception handling with meaningful error messages
5. **Transactional Management**: Proper use of @Transactional for database operations
6. **Lazy Loading**: Optimized queries using FetchType.LAZY
7. **Swagger Documentation**: Auto-generated API documentation
8. **Lombok**: Reduced boilerplate code with annotations

## Future Enhancements

- Authentication and Authorization (Spring Security)
- Payment gateway integration
- Email notifications for booking confirmations
- Rate limiting and caching
- Unit and integration tests
- Batch operations for bulk bookings
- Advanced search filters and sorting
- User reviews and ratings
- Promotional codes and discounts

## Author
Created as part of AI Spring Boot Hotel Booking System Project

