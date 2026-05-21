# 🎨 Visual Technology Stack Reference

## 🔗 Tech Stack Architecture Diagram

```
┌─────────────────────────────────── FRONT-END (Browser) ───────────────────────────────────────┐
│                  HTTP/JSON Requests & Responses                                               │
│  (Postman, cURL, JavaScript, Mobile App, etc.)                                                │
└────────────────────────────────────────────────────────────────────────────────────────────────┘
                                        ↓
┌────────────────────────────────── PRESENTATION LAYER ──────────────────────────────────────────┐
│  🌐 Spring Web MVC                                                                             │
│  ┌──────────────────────────────────────────────────────────────────────────────────────────┐  │
│  │  REST Controllers (Spring Boot 4.0.6)                                                    │  │
│  │  • HotelController       (@RestController, @RequestMapping("/api/v1/hotels"))           │  │
│  │  • RoomController        (@RestController, @RequestMapping("/api/v1/rooms"))            │  │
│  │  • BookingController     (@RestController, @RequestMapping("/api/v1/bookings"))         │  │
│  │                                                                                          │  │
│  │  Methods: GET, POST, PUT, DELETE                                                       │  │
│  │  Responses: JSON with HTTP Status Codes                                                │  │
│  │  Validation: @Valid, @NotNull, @NotBlank, etc. (Jakarta Bean Validation)               │  │
│  └──────────────────────────────────────────────────────────────────────────────────────────┘  │
│                                        ↓                                                       │
│  📖 API Documentation                                                                         │
│  • SpringDoc OpenAPI 3.0.2                                                                   │
│  • Swagger UI: http://localhost:8080/swagger-ui.html                                         │
│  • OpenAPI JSON: http://localhost:8080/api-docs                                              │
└────────────────────────────────────────────────────────────────────────────────────────────────┘
                                        ↓
┌────────────────────────────── BUSINESS LOGIC LAYER ────────────────────────────────────────────┐
│  🎯 Spring Services (Core Business Logic)                                                      │
│  ┌──────────────────────────────────────────────────────────────────────────────────────────┐  │
│  │  • HotelService       (@Service)  - Hotel operations                                    │  │
│  │  • RoomService        (@Service)  - Room operations & availability checks               │  │
│  │  • BookingService     (@Service)  - Booking logic & conflict detection                  │  │
│  │                                                                                          │  │
│  │  Features:                                                                              │  │
│  │  - @Transactional (Transaction Management)                                             │  │
│  │  - Business rule validation                                                            │  │
│  │  - Exception handling with custom exceptions                                           │  │
│  └──────────────────────────────────────────────────────────────────────────────────────────┘  │
└────────────────────────────────────────────────────────────────────────────────────────────────┘
                                        ↓
┌────────────────────────── DATA ACCESS LAYER (JPA) ───────────────────────────────────────────┐
│  💾 Spring Data JPA (Hibernate 6.x)                                                           │
│  ┌──────────────────────────────────────────────────────────────────────────────────────────┐  │
│  │  Repositories (Extended CrudRepository, JpaRepository)                                  │  │
│  │  • HotelRepository     (@Repository)  - Query: findByCity, findByRating, etc.          │  │
│  │  • RoomRepository      (@Repository)  - Query: Availability, Price Range filters       │  │
│  │  • BookingRepository   (@Repository)  - Query: Overlap detection, Guest queries        │  │
│  │                                                                                          │  │
│  │  Query Methods:                                                                        │  │
│  │  - @Query(JPQL) - Custom queries                                                      │  │
│  │  - Derived queries - Automatic query generation                                       │  │
│  │  - Custom methods - Business-specific queries                                         │  │
│  └──────────────────────────────────────────────────────────────────────────────────────────┘  │
│                                        ↓                                                       │
│  🗂️ Entity Mapping (ORM)                                                                      │
│  ┌──────────────────────────────────────────────────────────────────────────────────────────┐  │
│  │  • Hotel       @Entity - 1:N relationship with Room                                     │  │
│  │  • Room        @Entity - 1:N relationship with Booking (RoomType: ENUM)                │  │
│  │  • Booking     @Entity - Many:1 relationships (BookingStatus: ENUM)                    │  │
│  │                                                                                          │  │
│  │  Hibernate Features:                                                                   │  │
│  │  - Lazy Loading (@LazyCollection)                                                     │  │
│  │  - Eager Loading (@ManyToOne(fetch = FetchType.EAGER))                                │  │
│  │  - Cascading (@Cascade)                                                                │  │
│  │  - Validation (@NotNull, @Email, @Min, @Max, etc.)                                    │  │
│  │  - DDL Auto Management (ddl-auto=update)                                              │  │
│  └──────────────────────────────────────────────────────────────────────────────────────────┘  │
│                                        ↓                                                       │
│  🛠️ DTOs (Data Transfer Objects)                                                             │
│  ┌──────────────────────────────────────────────────────────────────────────────────────────┐  │
│  │  • HotelDTO    - Transfer hotel data (using @Builder from Lombok)                       │  │
│  │  • RoomDTO     - Transfer room data                                                     │  │
│  │  • BookingDTO  - Transfer booking data                                                  │  │
│  │                                                                                          │  │
│  │  Benefits: Decoupling API from database models, selective field exposure               │  │
│  └──────────────────────────────────────────────────────────────────────────────────────────┘  │
└────────────────────────────────────────────────────────────────────────────────────────────────┘
                                        ↓
┌─────────────────────────── EXCEPTION HANDLING LAYER ────────────────────────────────────────────┐
│  🛡️ Global Exception Handler                                                                   │
│  ┌──────────────────────────────────────────────────────────────────────────────────────────┐  │
│  │  @ControllerAdvice - Centralized exception handling                                     │  │
│  │  • ResourceNotFoundException     - 404 Not Found                                       │  │
│  │  • BookingConflictException      - 409 Conflict (Date overlaps)                        │  │
│  │  • ValidationException           - 400 Bad Request (Input validation)                  │  │
│  │  • ErrorResponse                 - Standardized error response format                  │  │
│  │                                                                                          │  │
│  │  Returns: JSON error responses with HTTP status codes                                  │  │
│  └──────────────────────────────────────────────────────────────────────────────────────────┘  │
└────────────────────────────────────────────────────────────────────────────────────────────────┘
                                        ↓
┌──────────────────────────────── DATABASE LAYER ──────────────────────────────────────────────┐
│  🗄️ MySQL 8.0+ Database                                                                      │
│  ┌──────────────────────────────────────────────────────────────────────────────────────────┐  │
│  │  JDBC Driver: MySQL Connector/J (com.mysql.cj.jdbc.Driver)                             │  │
│  │                                                                                          │  │
│  │  Tables:                                                                               │  │
│  │  • hotels (id, name, email, address, city, state, zipCode, phoneNumber, rating)      │  │
│  │  • rooms  (id, hotel_id, roomNumber, roomType, capacity, pricePerNight, available)   │  │
│  │  • bookings (id, room_id, guestName, email, checkInDate, checkOutDate, totalPrice)  │  │
│  │                                                                                          │  │
│  │  Relationships:                                                                        │  │
│  │  Hotel (1) ──→ (+) Room (1) ──→ (+) Booking                                           │  │
│  │                                                                                          │  │
│  │  Indexes: On frequently searched columns for performance                              │  │
│  │  Constraints: Unique, Foreign Keys, Not Null                                          │  │
│  └──────────────────────────────────────────────────────────────────────────────────────────┘  │
│                                                                                                │
│  Connection Pool:                                                                            │
│  • HikariCP (Built-in Spring Boot)                                                         │
│  • Configurable pool size                                                                  │
│  • Connection timeout management                                                           │
└────────────────────────────────────────────────────────────────────────────────────────────────┘
```

---

## 📦 Dependency Layers

```
┌─ SPRING BOOT 4.0.6 ─────────────────────────────────────────────────────────────────┐
│                                                                                       │
│  ├─ spring-boot-starter-webmvc                                                      │
│  │  ├─ Spring Web MVC                                                              │
│  │  ├─ Tomcat (Embedded Web Server)                                                │
│  │  └─ Jackson JSON (Serialization)                                               │
│  │                                                                                  │
│  ├─ spring-boot-starter-data-jpa                                                   │
│  │  ├─ Hibernate ORM (JPA Implementation)                                         │
│  │  ├─ Spring Data JPA                                                            │
│  │  ├─ Database connection pooling                                                │
│  │  └─ Transaction management                                                     │
│  │                                                                                  │
│  ├─ spring-boot-starter-validation                                                 │
│  │  ├─ Jakarta Bean Validation API                                                │
│  │  └─ Hibernate Validator                                                        │
│  │                                                                                  │
│  ├─ springdoc-openapi-starter-webmvc-ui (v3.0.2)                                   │
│  │  ├─ OpenAPI 3.0 Specification                                                  │
│  │  ├─ Swagger UI (Embedded)                                                      │
│  │  └─ API documentation generation                                               │
│  │                                                                                  │
│  ├─ mysql-connector-j (Runtime)                                                     │
│  │  └─ JDBC Driver for MySQL                                                      │
│  │                                                                                  │
│  ├─ lombok                                                                          │
│  │  ├─ @Data (Getter, Setter, toString, etc.)                                     │
│  │  ├─ @Builder (Builder pattern)                                                 │
│  │  ├─ @AllArgsConstructor                                                        │
│  │  └─ @NoArgsConstructor                                                         │
│  │                                                                                  │
│  └─ spring-boot-starter-test (Scope: test)                                         │
│     ├─ JUnit 5                                                                     │
│     ├─ Mockito                                                                     │
│     ├─ AssertJ                                                                     │
│     └─ Spring Boot Test utilities                                                  │
│                                                                                     │
└─────────────────────────────────────────────────────────────────────────────────────┘

┌─ BUILD & TOOLING ──────────────────────────────────────────────────────────────────┐
│                                                                                     │
│  Maven 3.6+                                                                        │
│  ├─ spring-boot-maven-plugin                                                      │
│  ├─ Dependency management                                                         │
│  ├─ Build lifecycle: clean, compile, test, package, install, deploy              │
│  └─ Multi-module build support                                                   │
│                                                                                     │
├─ VERSION MANAGEMENT ──────────────────────────────────────────────────────────────┤
│  Git (Version Control)                                                             │
│  └─ Semantic Versioning (1.0.0)                                                   │
│                                                                                     │
└─────────────────────────────────────────────────────────────────────────────────────┘
```

---

## 🔄 Request-Response Flow

```
CLIENT REQUEST
    ↓
┌─ HTTP REQUEST (JSON) ─────────────────────────────────┐
│ POST /api/v1/bookings                                 │
│ Content-Type: application/json                        │
│ {                                                     │
│   "roomId": 1,                                        │
│   "guestName": "John Doe",                            │
│   "guestEmail": "john@example.com",                   │
│   "checkInDate": "2026-05-20",                        │
│   "checkOutDate": "2026-05-23"                        │
│ }                                                     │
└───────────────────────────────────────────────────────┘
    ↓
┌─ SPRING DISPATCHER SERVLET ───────────────────────────┐
│ Routes request to appropriate controller              │
└───────────────────────────────────────────────────────┘
    ↓
┌─ CONTROLLER LAYER ────────────────────────────────────┐
│ @PostMapping("/bookings")                             │
│ public ResponseEntity<BookingDTO> createBooking(      │
│   @Valid @RequestBody BookingDTO request              │
│ )                                                     │
│ ↓ Validates input using Jakarta validators           │
└───────────────────────────────────────────────────────┘
    ↓
┌─ SERVICE LAYER ───────────────────────────────────────┐
│ bookingService.createBooking(request)                 │
│ ↓ Business logic execution                            │
│ ↓ Check availability                                  │
│ ↓ Calculate price                                     │
│ ↓ @Transactional applied                              │
└───────────────────────────────────────────────────────┘
    ↓
┌─ REPOSITORY LAYER ────────────────────────────────────┐
│ Converts business objects to JPA entities             │
│ bookingRepository.save(bookingEntity)                 │
│ ↓ Hibernate handles entity mapping                    │
└───────────────────────────────────────────────────────┘
    ↓
┌─ DATABASE LAYER ──────────────────────────────────────┐
│ MySQL INSERT statement                                │
│ INSERT INTO bookings (...) VALUES (...)               │
│ ↓ JDBC executes SQL                                   │
└───────────────────────────────────────────────────────┘
    ↓
┌─ RESPONSE CHAIN ──────────────────────────────────────┐
│ 1. Entity returned from database                      │
│ 2. Entity converted to DTO (Lombok @Builder)          │
│ 3. DTO serialized to JSON (Jackson)                   │
│ 4. HTTP Response with 201 Created                     │
└───────────────────────────────────────────────────────┘
    ↓
CLIENT RESPONSE
{
  "id": 1,
  "roomId": 1,
  "guestName": "John Doe",
  "guestEmail": "john@example.com",
  "checkInDate": "2026-05-20",
  "checkOutDate": "2026-05-23",
  "totalPrice": 900.00,
  "bookingStatus": "PENDING"
}
```

---

## 🎯 URL Mapping Reference

```
Base URL: http://localhost:8080/api/v1

HOTEL ENDPOINTS:
├─ POST   /hotels              → Create new hotel
├─ GET    /hotels              → List all hotels
├─ GET    /hotels/{id}         → Get hotel details
├─ GET    /hotels/city/{city}  → Find by city
├─ GET    /hotels/rating/{rating} → Find by rating
├─ PUT    /hotels/{id}         → Update hotel
└─ DELETE /hotels/{id}         → Delete hotel

ROOM ENDPOINTS:
├─ POST   /rooms               → Create room
├─ GET    /rooms               → List all rooms
├─ GET    /rooms/{id}          → Get room details
├─ GET    /rooms/hotel/{hotelId}     → Get hotel's rooms
├─ GET    /rooms/hotel/{hotelId}/available  → Available rooms
├─ GET    /rooms/hotel/{hotelId}/price-range  → Filter by price
├─ PUT    /rooms/{id}          → Update room
└─ DELETE /rooms/{id}          → Delete room

BOOKING ENDPOINTS:
├─ POST   /bookings            → Create booking
├─ GET    /bookings            → List all bookings
├─ GET    /bookings/{id}       → Get booking details
├─ GET    /bookings/guest/email/{email}  → Guest's bookings
├─ GET    /bookings/room/{roomId}/availability  → Check availability
├─ PUT    /bookings/{id}       → Update booking
├─ PUT    /bookings/{id}/check-in   → Check in
├─ PUT    /bookings/{id}/check-out  → Check out
├─ PUT    /bookings/{id}/cancel     → Cancel booking
└─ DELETE /bookings/{id}       → Delete booking

DOCUMENTATION:
├─ GET    /swagger-ui.html     → Swagger UI (Interactive API docs)
└─ GET    /api-docs            → OpenAPI JSON specification
```

---

## 🔐 Authentication (Feature Ready - Not Implemented Yet)

**Future Enhancement Path:**
```
Spring Security 6.x
├─ JWT Token Generator
├─ OAuth2 / OpenID Connect
├─ Role-Based Access Control (RBAC)
├─ @PreAuthorize("hasRole('ADMIN')")
└─ @Secured("ROLE_USER")
```

---

## 📊 Data Model Relationships

```
┌──────────────────┐
│     Hotel        │
├──────────────────┤
│ id (PK)          │
│ name             │
│ email            │
│ address          │
│ city             │
│ state            │
│ zipCode          │
│ phoneNumber      │
│ rating           │
└────────┬─────────┘
         │ (1:N)
         │
         ↓
┌──────────────────┐
│      Room        │
├──────────────────┤
│ id (PK)          │
│ hotel_id (FK)    │ ─→ Links to Hotel
│ roomNumber       │
│ roomType (ENUM)  │
│ capacity         │
│ pricePerNight    │
│ available        │
└────────┬─────────┘
         │ (1:N)
         │
         ↓
┌──────────────────┐
│    Booking       │
├──────────────────┤
│ id (PK)          │
│ room_id (FK)     │ ─→ Links to Room
│ guestName        │
│ guestEmail       │
│ checkInDate      │
│ checkOutDate     │
│ totalPrice       │
│ bookingStatus    │
│ specialRequests  │
└──────────────────┘

ENUMS:
RoomType: SINGLE, DOUBLE, SUITE, DELUXE, PENTHOUSE
BookingStatus: PENDING, CONFIRMED, CHECKED_IN, CHECKED_OUT, CANCELLED
```

---

## 🚀 Deployment Architecture

```
Development Environment:
├─ Local Machine
├─ Java 17 JDK
├─ MySQL 8.0 Database
└─ IDE (IntelliJ IDEA / VS Code)
         ↓
Production Deployment Options:
├─ Traditional Server (Linux/Windows)
│  └─ java -jar app.jar
├─ Docker Container
│  └─ Docker Build → Run → Deploy
├─ Cloud Platforms
│  ├─ AWS (Elastic Beanstalk, EC2)
│  ├─ Google Cloud (Cloud Run, App Engine)
│  ├─ Azure (App Service)
│  └─ Heroku
└─ Kubernetes (K8s) for Microservices
```

---

## 📚 Learning Path

```
Beginner
├─ Learn Java Basics
├─ Understand REST APIs
└─ Spring Boot Fundamentals

Intermediate
├─ Spring MVC Architecture
├─ JPA/Hibernate Mapping
├─ Database Design & SQL
└─ REST Best Practices

Advanced
├─ Microservices Architecture
├─ Spring Cloud
├─ Spring Security
├─ Testing & CI/CD
└─ Docker & Kubernetes
```

---

This project demonstrates **ALL Intermediate level concepts!** 🎯


