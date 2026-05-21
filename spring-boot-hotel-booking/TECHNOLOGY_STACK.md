# 🛠️ Technology Stack & References

## 📋 Complete Technology Stack

### Backend Framework
| Technology | Version | Purpose | Reference |
|-----------|---------|---------|-----------|
| **Spring Boot** | 4.0.6 | Main application framework | [spring.io](https://spring.io) |
| **Spring Data JPA** | Latest (included in Boot 4.0.6) | ORM and database abstraction | [spring.io/projects/spring-data-jpa](https://spring.io/projects/spring-data-jpa) |
| **Hibernate** | 6.x (included) | JPA implementation | [hibernate.org](https://hibernate.org) |
| **Spring Web MVC** | Latest (included in Boot 4.0.6) | Web framework for REST APIs | [spring.io/guides/gs/serving-web-content](https://spring.io/guides/serving-web-content) |

### Language & Runtime
| Technology | Version | Purpose | Reference |
|-----------|---------|---------|-----------|
| **Java** | 17 LTS | Programming language | [oracle.com/java](https://www.oracle.com/java/) |
| **JDK 17** | 17.0+ | Java Development Kit | [openjdk.java.net](https://openjdk.java.net/) |

### Database
| Technology | Version | Purpose | Reference |
|-----------|---------|---------|-----------|
| **MySQL** | 8.0+ | Relational database | [mysql.com](https://www.mysql.com) |
| **MySQL Connector/J** | Latest (from pom.xml) | JDBC driver for MySQL | [dev.mysql.com/downloads/connector/j/](https://dev.mysql.com/downloads/connector/j/) |

### Build & Dependency Management
| Technology | Version | Purpose | Reference |
|-----------|---------|---------|-----------|
| **Maven** | 3.6+ | Build automation tool | [maven.apache.org](https://maven.apache.org) |
| **Spring Boot Maven Plugin** | Latest | Spring Boot specific Maven plugin | [spring.io/guides/gs/maven](https://spring.io/guides/gs/maven) |

### Validation & Constraints
| Technology | Version | Purpose | Reference |
|-----------|---------|---------|-----------|
| **Jakarta Bean Validation** | 3.0+ (included in Boot 4.0.6) | Data validation framework | [beanvalidation.org](https://beanvalidation.org) |

### Code Enhancement
| Technology | Version | Purpose | Reference |
|-----------|---------|---------|-----------|
| **Lombok** | Latest (from pom.xml) | Reduces boilerplate code (@Data, @Builder, etc.) | [projectlombok.org](https://projectlombok.org) |

### API Documentation
| Technology | Version | Purpose | Reference |
|-----------|---------|---------|-----------|
| **SpringDoc OpenAPI** | 3.0.2 | OpenAPI 3.0 specification | [springdoc.org](https://springdoc.org) |
| **Swagger UI** | 4.x (included via SpringDoc) | Interactive API documentation | [swagger.io](https://swagger.io) |

### Testing
| Technology | Version | Purpose | Reference |
|-----------|---------|---------|-----------|
| **JUnit 5** | Latest (included in Boot 4.0.6) | Unit testing framework | [junit.org/junit5](https://junit.org/junit5) |
| **Mockito** | Latest (included) | Mocking framework | [mockito.org](https://mockito.org) |
| **Spring Boot Test** | Latest (included) | Spring Boot testing utilities | [spring.io/guides/gs/testing-web](https://spring.io/guides/gs/testing-web) |

## 📦 Dependencies Overview

### From pom.xml
```xml
<dependencies>
    <!-- Spring Boot Starters -->
    <dependency>spring-boot-starter-data-jpa</dependency>
    <dependency>spring-boot-starter-validation</dependency>
    <dependency>spring-boot-starter-webmvc</dependency>
    
    <!-- API Documentation -->
    <dependency>springdoc-openapi-starter-webmvc-ui:3.0.2</dependency>
    
    <!-- Database -->
    <dependency>mysql-connector-j (runtime)</dependency>
    
    <!-- Code Enhancement -->
    <dependency>lombok (optional)</dependency>
    
    <!-- Testing (scope=test) -->
    <dependency>spring-boot-starter-data-jpa-test</dependency>
    <dependency>spring-boot-starter-validation-test</dependency>
    <dependency>spring-boot-starter-webmvc-test</dependency>
</dependencies>
```

## 🏗️ Architectural Layers

### 1. **Presentation Layer (REST Controllers)**
- **HotelController** - Manages hotel-related endpoints
- **RoomController** - Manages room-related endpoints
- **BookingController** - Manages booking-related endpoints
- **OpenApiConfig** - Configures Swagger/OpenAPI documentation

### 2. **Business Logic Layer (Services)**
- **HotelService** - Business logic for hotel operations
- **RoomService** - Business logic for room operations
- **BookingService** - Business logic for booking operations
- Transaction management with `@Transactional`
- Validation and error handling

### 3. **Data Access Layer (Repositories)**
- **HotelRepository** - JPA interface for Hotel entity
- **RoomRepository** - JPA interface for Room entity
- **BookingRepository** - JPA interface for Booking entity
- Custom query methods using `@Query` annotations
- JPQL and derived query methods

### 4. **Domain Model Layer (Entities)**
- **Hotel** - Hotel entity with relationships
- **Room** - Room entity with enums (RoomType)
- **Booking** - Booking entity with enums (BookingStatus)
- JPA annotations for ORM mapping
- Relationships: Hotel (1:N) Room (1:N) Booking

### 5. **DTO Layer (Transfer Objects)**
- **HotelDTO** - Data transfer object for Hotel
- **RoomDTO** - Data transfer object for Room
- **BookingDTO** - Data transfer object for Booking
- Lombok `@Builder` for easy object creation

### 6. **Exception Handling Layer**
- **GlobalExceptionHandler** - Centralized exception handling
- **ResourceNotFoundException** - Custom exception for not found resources
- **BookingConflictException** - Custom exception for booking conflicts
- **ErrorResponse** - Standardized error response format

## 🗄️ Database Design

### Entity Relationships
```
Hotel (1) ──── (N) Room (1) ──── (N) Booking
```

### Key Tables
1. **hotels** - Hotel information with unique constraints
2. **rooms** - Room details with foreign key to hotels
3. **bookings** - Booking records with foreign key to rooms

### Enums & Status Values
- **RoomType**: SINGLE, DOUBLE, SUITE, DELUXE, PENTHOUSE
- **BookingStatus**: PENDING, CONFIRMED, CHECKED_IN, CHECKED_OUT, CANCELLED

## 🔍 Key Features & Technologies Used

| Feature | Technology Used |
|---------|-----------------|
| REST API Endpoints | Spring Web MVC |
| Database Persistence | Spring Data JPA + Hibernate |
| Input Validation | Jakarta Bean Validation |
| API Documentation | SpringDoc OpenAPI + Swagger UI |
| Automatic DDL Management | Hibernate (ddl-auto=update) |
| SQL Formatting | Hibernate SQLFormattingListener |
| Lazy Loading | Hibernate proxy LazyInitializationException handling |
| Transaction Management | Spring @Transactional |
| Dependency Injection | Spring IoC Container |
| Logging | Spring Boot Logging (SLF4J + Logback) |
| JSON Serialization | Jackson (included in Spring Boot) |

## 📚 Best Practices Implemented

1. **Layered Architecture** - Clear separation of concerns
2. **DTO Pattern** - Decoupling API from domain models
3. **Service Layer** - Centralized business logic
4. **Exception Handling** - Global exception handler
5. **Validation** - Input validation at multiple layers
6. **JPA Relationships** - Proper entity relationships (@OneToMany, @ManyToOne)
7. **Query Optimization** - Efficient JPQL queries with joins
8. **Transaction Management** - Proper transaction boundaries
9. **API Documentation** - OpenAPI 3.0 / Swagger UI integration
10. **Code Quality** - Lombok for reducing boilerplate code

## 🚀 Performance Optimizations

- **Lazy Loading**: Entities load relationships on demand
- **Query Optimization**: Custom queries to fetch only needed data
- **Connection Pooling**: Built-in database connection pooling
- **Indexed Columns**: Database indexes on frequently queried fields
- **Read-Only Transactions**: Optimized for read-heavy operations
- **Lazy Initialization**: Single queries instead of N+1 problems

## 📖 Learning Resources

### Official Documentation
- [Spring Boot Official Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA Documentation](https://spring.io/projects/spring-data-jpa)
- [Hibernate ORM Guide](https://hibernate.org/orm/documentation/)
- [Jakarta Bean Validation](https://beanvalidation.org/)
- [SpringDoc OpenAPI](https://springdoc.org/)

### Tutorials & Guides
- [Spring Boot Tutorial by Baeldung](https://www.baeldung.com/spring-boot)
- [REST API Best Practices](https://www.restapitutorial.com/)
- [JPA/Hibernate Tutorial](https://www.java-codezone.com/p/jpa-hibernate-tutorial.html)
- [Spring Data JPA Guide](https://www.baeldung.com/spring-data-jpa)
- [Swagger/OpenAPI Integration](https://www.baeldung.com/swagger-2-documentation-for-spring-rest-api)

### Community Resources
- [Stack Overflow - Spring Boot Tag](https://stackoverflow.com/questions/tagged/spring-boot)
- [Stack Overflow - JPA/Hibernate Tag](https://stackoverflow.com/questions/tagged/jpa)
- [Spring Community Forum](https://spring.io/)

## 🔗 External Tools & Services

| Tool | Purpose | Link |
|------|---------|------|
| **GitHub** | Version control & collaboration | [github.com](https://github.com) |
| **Maven Central** | Dependency repository | [repo.maven.apache.org](https://repo.maven.apache.org) |
| **Spring Initializr** | Project bootstrapping | [start.spring.io](https://start.spring.io) |
| **Postman** | API testing tool | [postman.com](https://postman.com) |
| **IntelliJ IDEA** | IDE (recommended) | [jetbrains.com/idea](https://www.jetbrains.com/idea/) |
| **MySQL Workbench** | Database management | [mysql.com/workbench](https://www.mysql.com/products/workbench/) |

## 📊 Development Workflow

```
Git Repository (GitHub)
    ↓
Clone → Local Development
    ↓
Make Changes & Test
    ↓
Commit Changes
    ↓
Push to GitHub
    ↓
Create Pull Request (if needed)
    ↓
Code Review → Merge
```

## 🎯 Recommended Development Setup

```powershell
# System Requirements
- Windows 10/11 or Linux/macOS
- Java 17 JDK installed
- MySQL 8.0+ installed
- Git installed
- IDE: IntelliJ IDEA (Community or Ultimate)

# Optional Tools
- Postman for API testing
- MySQL Workbench for database management
- Docker for containerization
- GitHub Desktop for GUI-based Git operations
```

## 📝 Configuration Details

### application.properties
```properties
# MySQL Database
spring.datasource.url=jdbc:mysql://localhost:3306/hotel_booking_db
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Hibernate/JPA
spring.jpa.database-platform=MySQL8
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Server
server.port=8080

# Swagger/OpenAPI
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.api-docs.path=/api-docs
```

## 🔐 Security Considerations (Future Enhancements)

- [ ] Add Spring Security for authentication
- [ ] Implement JWT tokens for API authorization
- [ ] Add CORS configuration
- [ ] Implement rate limiting
- [ ] Add input sanitization
- [ ] Use environment variables for sensitive data

---

**Last Updated**: May 21, 2026  
**Project Version**: 1.0.0  
**Spring Boot Version**: 4.0.6  
**Java Version**: 17 LTS

