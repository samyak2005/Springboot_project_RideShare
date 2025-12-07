# RideShare Backend

Spring Boot backend for a ride sharing application with JWT auth and MongoDB.

## Tech Stack
- Spring Boot 3.2.0
- MongoDB
- JWT Authentication
- Maven

## Setup

1. Install and start MongoDB
```bash
brew services start mongodb-community
```

2. Run the application
```bash
mvn spring-boot:run
```

Server runs on port 8081

## API Endpoints

### Auth
- `POST /api/auth/register` - Register user/driver
- `POST /api/auth/login` - Login and get JWT token

### Rides (User)
- `POST /api/v1/rides` - Request a ride
- `GET /api/v1/user/rides` - Get my rides

### Driver
- `GET /api/v1/driver/rides/requests` - View pending requests
- `POST /api/v1/driver/rides/{id}/accept` - Accept a ride

### Complete Ride
- `POST /api/v1/rides/{id}/complete` - Mark ride as completed

## Example Requests

Register:
```bash
curl -X POST http://localhost:8081/api/auth/register \
-H "Content-Type: application/json" \
-d '{"username":"john","password":"1234","role":"ROLE_USER"}'
```

Login:
```bash
curl -X POST http://localhost:8081/api/auth/login \
-H "Content-Type: application/json" \
-d '{"username":"john","password":"1234"}'
```

Create Ride:
```bash
curl -X POST http://localhost:8081/api/v1/rides \
-H "Authorization: Bearer YOUR_TOKEN" \
-H "Content-Type: application/json" \
-d '{"pickupLocation":"Location A","dropLocation":"Location B"}'
```

## Configuration

Edit `src/main/resources/application.properties` to change:
- Server port
- MongoDB URI
- JWT secret key

## Notes

Make sure MongoDB is running before starting the app. Default database name is `rideshare`.
