# Hotel Booking System - API Testing Guide

## API Base URL
```
http://localhost:8080/api/v1
```

## Swagger UI
```
http://localhost:8080/swagger-ui.html
```

## Hotel API Examples

### 1. Create a Hotel
```bash
curl -X POST http://localhost:8080/api/v1/hotels \
  -H "Content-Type: application/json" \
  -d '{
    "name": "New Luxury Hotel",
    "description": "A brand new luxury hotel with world-class amenities",
    "address": "999 Elite Avenue",
    "city": "Los Angeles",
    "state": "CA",
    "zipCode": "90001",
    "phoneNumber": "213-555-0600",
    "email": "luxury@hotel.com",
    "rating": 4.9
  }'
```

### 2. Get All Hotels
```bash
curl -X GET http://localhost:8080/api/v1/hotels
```

### 3. Get Hotel by ID
```bash
curl -X GET http://localhost:8080/api/v1/hotels/1
```

### 4. Get Hotels by City
```bash
curl -X GET http://localhost:8080/api/v1/hotels/city/New%20York
```

### 5. Get Hotels by City and State
```bash
curl -X GET http://localhost:8080/api/v1/hotels/location/Miami/FL
```

### 6. Get Hotels by Minimum Rating
```bash
curl -X GET http://localhost:8080/api/v1/hotels/rating/4.5
```

### 7. Update Hotel
```bash
curl -X PUT http://localhost:8080/api/v1/hotels/1 \
  -H "Content-Type: application/json" \
  -d '{
    "rating": 4.9
  }'
```

### 8. Delete Hotel
```bash
curl -X DELETE http://localhost:8080/api/v1/hotels/1
```

---

## Room API Examples

### 1. Create a Room
```bash
curl -X POST http://localhost:8080/api/v1/rooms \
  -H "Content-Type: application/json" \
  -d '{
    "roomNumber": "106",
    "roomType": "SUITE",
    "capacity": 4,
    "pricePerNight": 400.00,
    "description": "Spacious suite with living area",
    "available": true,
    "hotelId": 1
  }'
```

### 2. Get All Rooms
```bash
curl -X GET http://localhost:8080/api/v1/rooms
```

### 3. Get Room by ID
```bash
curl -X GET http://localhost:8080/api/v1/rooms/1
```

### 4. Get Rooms by Hotel ID
```bash
curl -X GET http://localhost:8080/api/v1/rooms/hotel/1
```

### 5. Get Available Rooms by Hotel ID
```bash
curl -X GET http://localhost:8080/api/v1/rooms/hotel/1/available
```

### 6. Get Rooms by Type
```bash
curl -X GET http://localhost:8080/api/v1/rooms/hotel/1/type/DOUBLE
```

### 7. Get Rooms in Price Range
```bash
curl -X GET "http://localhost:8080/api/v1/rooms/hotel/1/price-range?minPrice=100&maxPrice=400"
```

### 8. Get Rooms by Capacity
```bash
curl -X GET http://localhost:8080/api/v1/rooms/hotel/1/capacity/4
```

### 9. Update Room
```bash
curl -X PUT http://localhost:8080/api/v1/rooms/1 \
  -H "Content-Type: application/json" \
  -d '{
    "available": false
  }'
```

### 10. Delete Room
```bash
curl -X DELETE http://localhost:8080/api/v1/rooms/1
```

---

## Booking API Examples

### 1. Create a Booking
```bash
curl -X POST http://localhost:8080/api/v1/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "roomId": 2,
    "guestName": "David Wilson",
    "guestEmail": "david.wilson@email.com",
    "guestPhoneNumber": "212-555-2001",
    "checkInDate": "2026-05-20",
    "checkOutDate": "2026-05-23",
    "specialRequests": "Extra pillows and late checkout if possible"
  }'
```

### 2. Get All Bookings
```bash
curl -X GET http://localhost:8080/api/v1/bookings
```

### 3. Get Booking by ID
```bash
curl -X GET http://localhost:8080/api/v1/bookings/1
```

### 4. Get Bookings by Guest Email
```bash
curl -X GET http://localhost:8080/api/v1/bookings/guest/email/john.smith@email.com
```

### 5. Get Bookings by Guest Name
```bash
curl -X GET http://localhost:8080/api/v1/bookings/guest/name/John%20Smith
```

### 6. Get Bookings by Room ID
```bash
curl -X GET http://localhost:8080/api/v1/bookings/room/1
```

### 7. Get Active Bookings for a Room
```bash
curl -X GET http://localhost:8080/api/v1/bookings/room/1/active
```

### 8. Get Bookings by Status
```bash
curl -X GET http://localhost:8080/api/v1/bookings/status/CONFIRMED
```

### 9. Check Room Availability
```bash
curl -X GET "http://localhost:8080/api/v1/bookings/room/1/availability?checkInDate=2026-05-25&checkOutDate=2026-05-28"
```

### 10. Update Booking
```bash
curl -X PUT http://localhost:8080/api/v1/bookings/1 \
  -H "Content-Type: application/json" \
  -d '{
    "guestName": "John Smith Updated",
    "specialRequests": "Updated special requests"
  }'
```

### 11. Cancel Booking
```bash
curl -X PUT http://localhost:8080/api/v1/bookings/1/cancel
```

### 12. Check In Booking
```bash
curl -X PUT http://localhost:8080/api/v1/bookings/1/check-in
```

### 13. Check Out Booking
```bash
curl -X PUT http://localhost:8080/api/v1/bookings/1/check-out
```

### 14. Delete Booking
```bash
curl -X DELETE http://localhost:8080/api/v1/bookings/1
```

---

## Using Postman

### 1. Import Collection
- Create a new Postman collection
- Add requests using the above examples
- Set base URL to `http://localhost:8080/api/v1`

### 2. Environment Variables
```json
{
  "base_url": "http://localhost:8080",
  "api_prefix": "/api/v1"
}
```

### 3. Common Headers
```
Content-Type: application/json
Accept: application/json
```

---

## Error Responses

### 404 Not Found
```json
{
  "status": 404,
  "error": "NOT_FOUND",
  "message": "Hotel not found with id: 999",
  "timestamp": "2026-05-05T21:39:35",
  "path": "/api/v1/hotels/999"
}
```

### 409 Conflict (Room Not Available)
```json
{
  "status": 409,
  "error": "CONFLICT",
  "message": "Room is not available for the selected dates",
  "timestamp": "2026-05-05T21:39:35",
  "path": "/api/v1/bookings"
}
```

### 500 Internal Server Error
```json
{
  "status": 500,
  "error": "INTERNAL_SERVER_ERROR",
  "message": "An unexpected error occurred",
  "timestamp": "2026-05-05T21:39:35",
  "path": "/api/v1/bookings"
}
```

---

## Testing Flow

### Complete Workflow
1. **Create a Hotel** - POST /api/v1/hotels
2. **Create Rooms** - POST /api/v1/rooms (add multiple rooms for the hotel)
3. **Check Availability** - GET /api/v1/rooms/hotel/{id}/available
4. **Create Booking** - POST /api/v1/bookings
5. **Update Booking** - PUT /api/v1/bookings/{id}
6. **Check In** - PUT /api/v1/bookings/{id}/check-in
7. **Check Out** - PUT /api/v1/bookings/{id}/check-out

### Data Validation Testing
- Try creating bookings with overlapping dates (should fail)
- Try creating hotel with duplicate email (should fail)
- Try checking in a non-confirmed booking (should fail)
- Try checking out a non-checked-in booking (should fail)

---

## Performance Testing

### Load Testing with Apache Bench
```bash
ab -n 1000 -c 10 http://localhost:8080/api/v1/hotels
```

### Concurrent Booking Creation
```bash
for i in {1..10}; do
  curl -X POST http://localhost:8080/api/v1/bookings ...
done
```

---

## Monitoring

### Check Application Logs
```bash
tail -f logs/application.log
```

### Database Query Monitoring
Enable in application.properties:
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## Tips

1. Use date format: `YYYY-MM-DD`
2. Price format: `XXXX.XX` (2 decimal places)
3. Always validate check-out date is after check-in date
4. Empty results indicate no data matches the criteria
5. Check timestamps in responses to verify operations

