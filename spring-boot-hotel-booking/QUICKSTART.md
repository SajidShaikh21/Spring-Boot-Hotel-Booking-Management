# Hotel Booking System - Quick Start Guide

## Prerequisites

- **Java 17** or higher
- **MySQL 8.0** or higher
- **Maven 3.6** or higher (or use the included mvnw wrapper)
- **Git** (optional, for version control)
- **Postman** or **cURL** (for API testing)

## Installation Steps

### 1. Clone or Extract Project

```bash
# If using git
git clone <repository-url>
cd ai-spring-boot-hotel-booking

# Or extract the provided zip file
```

### 2. Set Up MySQL Database

```bash
# Login to MySQL
mysql -u root -p

# Create database and user
CREATE DATABASE hotel_booking_db;
USE hotel_booking_db;

# Run the database schema script
source database_schema.sql;

# Verify tables
SHOW TABLES;
```

Or execute the SQL script from a GUI tool like MySQL Workbench.

### 3. Update Database Configuration

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hotel_booking_db
spring.datasource.username=root
spring.datasource.password=<your-mysql-password>
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

### 4. Build the Project

```bash
# Using Maven wrapper (Windows)
.\mvnw.cmd clean build

# Using Maven wrapper (Linux/Mac)
./mvnw clean build

# Or using Maven if installed globally
mvn clean build
```

### 5. Run the Application

```bash
# Using Maven wrapper
.\mvnw.cmd spring-boot:run

# Or directly with Java
java -jar target/ai-spring-boot-hotel-booking-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

### 6. Verify Installation

#### Option A: Using Swagger UI
- Open browser: http://localhost:8080/swagger-ui.html
- You should see all API endpoints documented

#### Option B: Using cURL
```bash
curl -X GET http://localhost:8080/api/v1/hotels
```

Expected response:
```json
[
  {
    "id": 1,
    "name": "Grand Plaza Hotel",
    "description": "Luxury 5-star hotel in the heart of the city",
    ...
  }
]
```

---

## Project Structure Overview

```
src/
├── main/
│   ├── java/com/dipdeveloper/ai_spring_boot_hotel_booking/
│   │   ├── entity/          # JPA Entities
│   │   ├── dto/             # DTOs
│   │   ├── repository/      # Spring Data JPA Repositories
│   │   ├── service/         # Business Logic
│   │   ├── controller/      # REST Controllers
│   │   └── exception/       # Exception Handlers
│   └── resources/
│       └── application.properties  # Configuration
│
└── test/
    └── java/               # Unit/Integration Tests

ARCHITECTURE.md             # Detailed architecture documentation
API_TESTING_GUIDE.md       # API testing examples
database_schema.sql        # Database schema and sample data
README.md                  # Project overview
```

---

## Key Configuration Files

### application.properties
```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/hotel_booking_db
spring.datasource.username=root
spring.datasource.password=root

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Swagger
springdoc.swagger-ui.path=/swagger-ui.html
```

### pom.xml Key Dependencies
```xml
- spring-boot-starter-web
- spring-boot-starter-data-jpa
- spring-boot-starter-validation
- mysql-connector-j
- lombok
- springdoc-openapi-starter-webmvc-ui
```

---

## Troubleshooting

### Issue: MySQL Connection Error
**Solution:**
```properties
# Ensure MySQL is running
# Check credentials in application.properties
# Verify database exists
```

### Issue: Port Already in Use
**Solution:**
```properties
# Change port in application.properties
server.port=8081
```

### Issue: Build Fails
**Solution:**
```bash
# Clean and rebuild
./mvnw.cmd clean install -U

# Delete .m2 cache if needed
rmdir /s /q %USERPROFILE%\.m2\repository
```

### Issue: Swagger UI Not Loading
**Solution:**
- Check if application is running on correct port
- Verify springdoc-openapi dependency is added
- Clear browser cache and reload

---

## Common API Workflows

### Workflow 1: Create and Book a Room

```bash
# 1. Create a hotel
curl -X POST http://localhost:8080/api/v1/hotels \
  -H "Content-Type: application/json" \
  -d '{"name":"Test Hotel","description":"Test","address":"123 St","city":"NYC","state":"NY","zipCode":"10001","phoneNumber":"555-0100","email":"test@hotel.com","rating":4.5}'

# 2. Create a room (replace {hotelId} with the ID from above response)
curl -X POST http://localhost:8080/api/v1/rooms \
  -H "Content-Type: application/json" \
  -d '{"roomNumber":"101","roomType":"DOUBLE","capacity":2,"pricePerNight":200,"description":"Cozy room","available":true,"hotelId":{hotelId}}'

# 3. Create a booking (replace {roomId} with the ID from above response)
curl -X POST http://localhost:8080/api/v1/bookings \
  -H "Content-Type: application/json" \
  -d '{"roomId":{roomId},"guestName":"John Doe","guestEmail":"john@example.com","guestPhoneNumber":"555-1000","checkInDate":"2026-05-20","checkOutDate":"2026-05-23"}'
```

### Workflow 2: Check Room Availability

```bash
# Check if a room is available for specific dates
curl -X GET "http://localhost:8080/api/v1/bookings/room/1/availability?checkInDate=2026-05-25&checkOutDate=2026-05-28"
```

### Workflow 3: Search Hotels

```bash
# Find all hotels in a city
curl -X GET http://localhost:8080/api/v1/hotels/city/New%20York

# Find available rooms in a hotel
curl -X GET http://localhost:8080/api/v1/rooms/hotel/1/available

# Find rooms within price range
curl -X GET "http://localhost:8080/api/v1/rooms/hotel/1/price-range?minPrice=100&maxPrice=300"
```

---

## Testing

### Run Unit Tests
```bash
./mvnw.cmd test
```

### Run Specific Test Class
```bash
./mvnw.cmd test -Dtest=HotelServiceImplTest
```

---

## Development Tips

### Enable SQL Logging
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### Auto Reload on Changes (Hot Reload)
```bash
./mvnw.cmd spring-boot:run -Dspring-boot.run.arguments="--server.port=8080"
```

### Access H2 Console (if using H2 for testing)
```
http://localhost:8080/h2-console
```

---

## Deployment

### Build Executable JAR
```bash
./mvnw.cmd clean package
```

Output: `target/ai-spring-boot-hotel-booking-0.0.1-SNAPSHOT.jar`

### Run JAR File
```bash
java -jar target/ai-spring-boot-hotel-booking-0.0.1-SNAPSHOT.jar
```

### Docker Deployment (Optional)
Create `Dockerfile`:
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/ai-spring-boot-hotel-booking-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

---

## Additional Resources

- **Spring Boot Documentation**: https://spring.io/projects/spring-boot
- **Spring Data JPA**: https://spring.io/projects/spring-data-jpa
- **MySQL Documentation**: https://dev.mysql.com/doc/
- **Swagger/OpenAPI**: https://swagger.io/
- **Lombok Documentation**: https://projectlombok.org/

---

## Support & Questions

For issues or questions:
1. Check the ARCHITECTURE.md for design details
2. Review API_TESTING_GUIDE.md for API usage
3. Check application logs for errors
4. Consult Spring Boot documentation

---

## Version Information

- Spring Boot: 4.0.6
- Java: 17
- MySQL: 8.0+
- Maven: 3.6+

---

Enjoy using the Hotel Booking System!

