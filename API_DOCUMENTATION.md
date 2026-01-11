# BookMyShow REST API Documentation

This document describes the REST API endpoints for the BookMyShow application.

## Base URL
```
http://localhost:8080/api
```

---

## Admin Controller
Base Path: `/api/admin`

### 1. Add Region
**Endpoint:** `POST /api/admin/region`

**Description:** Creates a new region in the system.

**Request Body:**
```json
{
  "name": "string"
}
```

**Response:**
```json
{
  "region": {
    "id": "long",
    "name": "string"
  },
  "responseStatus": "SUCCESS|FAILURE",
  "message": "string"
}
```

---

### 2. Add Theater
**Endpoint:** `POST /api/admin/theater`

**Description:** Creates a new theater in a specific region.

**Request Body:**
```json
{
  "theater_name": "string",
  "region_name": "string"
}
```

**Response:**
```json
{
  "theater": {
    "id": "long",
    "name": "string",
    "region": { ... }
  },
  "responseStatus": "SUCCESS|FAILURE",
  "message": "string"
}
```

---

### 3. Add Screen
**Endpoint:** `POST /api/admin/screen`

**Description:** Creates a new screen in a specific theater.

**Request Body:**
```json
{
  "screen_name": "string",
  "theater_name": "string"
}
```

**Response:**
```json
{
  "screen": {
    "id": "long",
    "name": "string",
    "theater": { ... }
  },
  "responseStatus": "SUCCESS|FAILURE",
  "message": "string"
}
```

---

### 4. Add Seat
**Endpoint:** `POST /api/admin/seat`

**Description:** Creates a new seat in a specific screen.

**Request Body:**
```json
{
  "number": "string",
  "seatTypeName": "string",
  "screenName": "string",
  "theaterName": "string",
  "row": "int",
  "col": "int"
}
```

**Response:**
```json
{
  "seat": {
    "id": "long",
    "number": "string",
    "seatType": { ... },
    "row": "int",
    "col": "int"
  },
  "responseStatus": "SUCCESS|FAILURE",
  "message": "string"
}
```

---

### 5. Add Movie
**Endpoint:** `POST /api/admin/movie`

**Description:** Creates a new movie in the system.

**Request Body:**
```json
{
  "movieName": "string",
  "movieFeatures": ["string"]
}
```

**Response:**
```json
{
  "movie": {
    "id": "long",
    "name": "string",
    "movieFeatures": [ ... ]
  },
  "responseStatus": "SUCCESS|FAILURE",
  "message": "string"
}
```

---

### 6. Add Show
**Endpoint:** `POST /api/admin/show`

**Description:** Creates a new show for a movie in a specific screen.

**Request Body:**
```json
{
  "movieName": "string",
  "startTime": "LocalDateTime",
  "endTime": "LocalDateTime",
  "theaterName": "string",
  "screenName": "string"
}
```

**Response:**
```json
{
  "show": {
    "id": "long",
    "movie": { ... },
    "startTime": "LocalDateTime",
    "endTime": "LocalDateTime",
    "screen": { ... }
  },
  "responseStatus": "SUCCESS|FAILURE",
  "message": "string"
}
```

---

### 7. Add User
**Endpoint:** `POST /api/admin/user`

**Description:** Creates a new user in the system.

**Request Body:**
```json
{
  "name": "string",
  "email": "string",
  "password": "string"
}
```

**Response:**
```json
{
  "user": {
    "id": "long",
    "name": "string",
    "email": "string"
  },
  "responseStatus": "SUCCESS|FAILURE",
  "message": "string"
}
```

---

## User Controller
Base Path: `/api/user`

### 1. User Login
**Endpoint:** `POST /api/user/login`

**Description:** Authenticates a user and returns user details.

**Request Body:**
```json
{
  "email": "string",
  "password": "string"
}
```

**Response:**
```json
{
  "user": {
    "id": "long",
    "name": "string",
    "email": "string",
    "password": ""
  },
  "responseStatus": "SUCCESS|FAILURE",
  "message": "string"
}
```

---

## Booking Controller
Base Path: `/api/booking`

### 1. Get All Movies
**Endpoint:** `GET /api/booking/movies`

**Description:** Retrieves a list of all available movies.

**Response:**
```json
[
  {
    "id": "long",
    "name": "string",
    "movieFeatures": [ ... ]
  }
]
```

---

### 2. Get Shows for a Movie
**Endpoint:** `GET /api/booking/shows/{movieName}`

**Description:** Retrieves all shows for a specific movie.

**Path Parameter:**
- `movieName` (string): Name of the movie

**Response:**
```json
[
  {
    "id": "long",
    "movie": { ... },
    "startTime": "LocalDateTime",
    "endTime": "LocalDateTime",
    "screen": { ... }
  }
]
```

---

### 3. Reserve Booking
**Endpoint:** `POST /api/booking/reserve`

**Description:** Creates a booking for a user for specific seats in a show.

**Request Body:**
```json
{
  "userId": "long",
  "showId": "long",
  "selectedSeatIds": ["long"]
}
```

**Response:**
```json
{
  "booking": {
    "id": "long",
    "user": { ... },
    "show": { ... },
    "bookingStatus": "string",
    "amount": "double"
  },
  "responseStatus": "SUCCESS|FAILURE",
  "message": "string"
}
```

---

## Testing the API

### Using cURL

#### Example: Add a Region
```bash
curl -X POST http://localhost:8080/api/admin/region \
  -H "Content-Type: application/json" \
  -d '{"name": "Mumbai"}'
```

#### Example: User Login
```bash
curl -X POST http://localhost:8080/api/user/login \
  -H "Content-Type: application/json" \
  -d '{"email": "user@example.com", "password": "password123"}'
```

#### Example: Get All Movies
```bash
curl -X GET http://localhost:8080/api/booking/movies
```

#### Example: Get Shows for a Movie
```bash
curl -X GET http://localhost:8080/api/booking/shows/Inception
```

### Using Postman

1. Import the endpoints into Postman
2. Set the base URL to `http://localhost:8080`
3. For POST requests, set the Content-Type header to `application/json`
4. Add the request body in JSON format

---

## Response Status Codes

- `200 OK` - Request successful
- `400 Bad Request` - Invalid request body or parameters
- `500 Internal Server Error` - Server error

## Common Response Fields

All response DTOs include:
- `responseStatus`: Either `SUCCESS` or `FAILURE`
- `message`: Additional information about the response (especially for errors)

---

## Notes

1. The application uses MySQL database. Ensure the database is running before starting the application.
2. Database configuration can be found in `application.properties`
3. All endpoints return JSON responses
4. The application follows REST best practices with proper HTTP methods (GET, POST)
5. Design patterns implemented: Factory, Strategy, Repository, DTO, Service Layer
