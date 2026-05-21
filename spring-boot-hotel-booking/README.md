# AI Spring Boot Hotel Booking System

A comprehensive Spring Boot 4 application implementing a multi-layered RESTful architecture for managing hotel bookings. This project demonstrates enterprise-grade software design patterns, best practices, and technologies.

## �� Overview

The Hotel Booking System is a complete backend solution for managing:
- **Hotels**: Create, search, and manage hotel properties
- **Rooms**: Manage room inventory with pricing and availability
- **Bookings**: Process bookings with conflict detection and status management

Built with **Spring Boot 4**, **Spring Data JPA**, and **MySQL**, this application showcases professional software development practices.

## ✨ Key Features

### 🏗️ Layered Architecture
- **Controller Layer**: REST API endpoints with comprehensive API documentation
- **Service Layer**: Business logic implementation with transaction management
- **Repository Layer**: Spring Data JPA with custom queries and JPQL
- **Entity Layer**: JPA models with relationships and validations
- **Exception Layer**: Centralized error handling and custom exceptions

### 🔍 Core Functionality
- ✅ Hotel management with rating and location-based search
- ✅ Dynamic room availability checking with overlap detection
- ✅ Intelligent booking system with automatic price calculation
- ✅ Booking status management (Pending → Confirmed → Checked In/Out → Cancelled)
- ✅ Guest information management and booking history
- ✅ Advanced queries for rooms (price range, capacity, type filtering)

### 📚 Technical Excellence
- 📖 Auto-generated API documentation with Swagger UI
- 🔒 Input validation using Jakarta Bean Validation
- 🔄 Transaction management with @Transactional
- 🗄️ Optimized queries with lazy loading
- 🛡️ Comprehensive exception handling
- 📝 Detailed logging and error responses

## 📋 Requirements

| Component | Version |
|-----------|---------|
| Java | 17 or higher |
| Spring Boot | 4.0.6 |
| MySQL | 8.0 or higher |
| Maven | 3.6 or higher |

## 🚀 Quick Start

### 1. Clone Repository
```bash
git clone <repository-url>
cd ai-spring-boot-hotel-booking
```

### 2. Set Up Database
```bash
mysql -u root -p
CREATE DATABASE hotel_booking_db;
USE hotel_booking_db;
source database_schema.sql;
```

### 3. Configure Database Connection
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hotel_booking_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### 4. Build and Run
```bash
# Build
./mvnw.cmd clean build

# Run
./mvnw.cmd spring-boot:run
```

### 5. Access Application
- 🌐 **API**: http://localhost:8080/api/v1
- 📖 **Swagger UI**: http://localhost:8080/swagger-ui.html
- 📄 **API Docs**: http://localhost:8080/api-docs

## 📚 Documentation

- **[Quick Start Guide](QUICKSTART.md)** - Step-by-step setup and getting started
- **[Architecture Documentation](ARCHITECTURE.md)** - Detailed system design and patterns
- **[API Testing Guide](API_TESTING_GUIDE.md)** - Complete API examples with cURL commands
- **[Database Schema](database_schema.sql)** - SQL schema with sample data

## 🏛️ Project Architecture

```
Hotel Booking System
│
├── REST Controllers
│   ├── HotelController
│   ├── RoomController
│   └── BookingController
│
├── Business Services
│   ├── HotelService
│   ├── RoomService
│   └── BookingService
│
├── Data Access (JPA)
│   ├── HotelRepository
│   ├── RoomRepository
│   └── BookingRepository
│
├── Domain Entities
│   ├── Hotel (1 → N Rooms)
│   ├── Room (1 → N Bookings)
│   └── Booking
│
├── DTOs (Data Transfer Objects)
│   ├── HotelDTO
│   ├── RoomDTO
│   └── BookingDTO
│
└── Exception Handling
    ├── ResourceNotFoundException
    ├── BookingConflictException
    └── GlobalExceptionHandler
```

## 🔌 API Endpoints

### Hotel Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/hotels` | Create hotel |
| GET | `/api/v1/hotels` | List all hotels |
| GET | `/api/v1/hotels/{id}` | Get hotel details |
| GET | `/api/v1/hotels/city/{city}` | Find by city |
| GET | `/api/v1/hotels/location/{city}/{state}` | Find by location |
| GET | `/api/v1/hotels/rating/{rating}` | Find by rating |
| PUT | `/api/v1/hotels/{id}` | Update hotel |
| DELETE | `/api/v1/hotels/{id}` | Delete hotel |

### Room Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/rooms` | Create room |
| GET | `/api/v1/rooms` | List all rooms |
| GET | `/api/v1/rooms/{id}` | Get room details |
| GET | `/api/v1/rooms/hotel/{hotelId}` | Get hotel rooms |
| GET | `/api/v1/rooms/hotel/{hotelId}/available` | Available rooms |
| GET | `/api/v1/rooms/hotel/{hotelId}/price-range` | By price range |
| PUT | `/api/v1/rooms/{id}` | Update room |
| DELETE | `/api/v1/rooms/{id}` | Delete room |

### Booking Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/bookings` | Create booking |
| GET | `/api/v1/bookings` | List all bookings |
| GET | `/api/v1/bookings/{id}` | Get booking details |
| GET | `/api/v1/bookings/guest/email/{email}` | Guest bookings |
| GET | `/api/v1/bookings/room/{roomId}/availability` | Check availability |
| PUT | `/api/v1/bookings/{id}` | Update booking |
| PUT | `/api/v1/bookings/{id}/check-in` | Check in |
| PUT | `/api/v1/bookings/{id}/check-out` | Check out |
| PUT | `/api/v1/bookings/{id}/cancel` | Cancel booking |
| DELETE | `/api/v1/bookings/{id}` | Delete booking |

## 🗄️ Database Model

### Hotel Table
- Stores hotel information with unique constraints on name and email
- Ratings for sorting and filtering
- Location-based indexing for searchability

### Room Table
- Linked to hotels via foreign key
- Room types: SINGLE, DOUBLE, SUITE, DELUXE, PENTHOUSE
- Availability status and pricing
- Compositional uniqueness (room number per hotel)

### Booking Table
- Links rooms to guest information
- Check-in/check-out dates for availability checking
- Booking states: PENDING, CONFIRMED, CHECKED_IN, CHECKED_OUT, CANCELLED
- Total price calculation based on duration

## 💡 Technology Stack

| Layer | Technology |
|-------|-----------|
| Framework | Spring Boot 4.0.6 |
| Language | Java 17 |
| Database | MySQL 8.0+ |
| ORM | Spring Data JPA + Hibernate |
| Validation | Jakarta Bean Validation |
| Annotations | Lombok |
| API Docs | SpringDoc OpenAPI / Swagger UI |
| Build Tool | Maven |

## 🎓 Learning Resources

This project demonstrates:
- ✅ Clean code principles and SOLID design patterns
- ✅ Layered architectural approach
- ✅ Spring Boot best practices
- ✅ RESTful API design
- ✅ JPA/Hibernate ORM usage
- ✅ Exception handling strategies
- ✅ Transaction management
- ✅ Query optimization techniques
- ✅ API documentation with Swagger
- ✅ Data validation and constraints

## 📊 Sample API Usage

### Create a Hotel
```bash
curl -X POST http://localhost:8080/api/v1/hotels \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Grand Plaza",
    "description": "Luxury hotel",
    "address": "123 Main St",
    "city": "New York",
    "state": "NY",
    "zipCode": "10001",
    "phoneNumber": "212-555-0100",
    "email": "info@grandplaza.com",
    "rating": 4.8
  }'
```

### Search Available Rooms
```bash
curl -X GET "http://localhost:8080/api/v1/rooms/hotel/1/price-range?minPrice=100&maxPrice=500"
```

### Check Room Availability
```bash
curl -X GET "http://localhost:8080/api/v1/bookings/room/1/availability?checkInDate=2026-05-20&checkOutDate=2026-05-23"
```

### Create a Booking
```bash
curl -X POST http://localhost:8080/api/v1/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "roomId": 1,
    "guestName": "John Doe",
    "guestEmail": "john@example.com",
    "guestPhoneNumber": "212-555-1000",
    "checkInDate": "2026-05-20",
    "checkOutDate": "2026-05-23",
    "specialRequests": "Late checkout"
  }'
```

For more examples, see [API Testing Guide](API_TESTING_GUIDE.md)

## 🔒 Exception Handling

The system handles various scenarios gracefully:

```json
{
  "status": 404,
  "error": "NOT_FOUND",
  "message": "Hotel not found with id: 999",
  "timestamp": "2026-05-05T21:39:35",
  "path": "/api/v1/hotels/999"
}
```

## 🧪 Testing

### Run Tests
```bash
./mvnw.cmd test
```

### Run Specific Test
```bash
./mvnw.cmd test -Dtest=BookingServiceImplTest
```

## 📈 Performance Considerations

- Lazy loading for relationships to avoid N+1 queries
- Indexed database columns for faster searches
- Read-only transactions where applicable
- Efficient JPQL queries with joins
- Connection pooling configuration

## 🛠️ Building and Deployment

### Build JAR
```bash
./mvnw.cmd clean package
```

### Run JAR
```bash
java -jar target/ai-spring-boot-hotel-booking-0.0.1-SNAPSHOT.jar
```

### With Docker
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/ai-spring-boot-hotel-booking-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

## 📝 Future Enhancements

- 🔐 Spring Security for authentication/authorization
- 💳 Payment gateway integration
- 📧 Email notifications for bookings
- ⭐ Guest reviews and ratings
- 🎟️ Promo codes and discounts
- 📱 Mobile app integration
- 📊 Admin dashboard
- 🔍 Advanced search filters
- 📅 Calendar availability view
- 🤖 AI-based recommendations

## 🤝 Contributing

Contributions are welcome! Please:
1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Open a pull request

## 📄 License

This project is licensed under the MIT License - see LICENSE file for details.

## 👨‍💼 Author

**AI Spring Boot Developer**
- Created: May 2026
- Project: Hotel Booking System
- Version: 1.0.0

## 🆘 Support

For issues or questions:
- 📖 Check [QUICKSTART.md](QUICKSTART.md) for setup help
- 📚 Review [ARCHITECTURE.md](ARCHITECTURE.md) for design details
- 🧪 See [API_TESTING_GUIDE.md](API_TESTING_GUIDE.md) for API usage
- 🐛 Check application logs for error details
- 📞 Contact the development team

---

**Happy Booking! 🎉**

Built with ❤️ using Spring Boot and Java

