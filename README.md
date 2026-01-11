# BookMyShow - REST Web Server Application

A comprehensive movie booking system built with Spring Boot, implementing multiple design patterns and exposing RESTful APIs.

## 🎯 Features

- **Admin Management**: Create and manage regions, theaters, screens, seats, movies, shows, and users
- **User Authentication**: Secure user login system
- **Booking System**: Browse movies, view shows, and reserve seats
- **RESTful API**: Complete REST API with proper HTTP methods and JSON responses

## 🏗️ Design Patterns Implemented

1. **Repository Pattern**: Data access abstraction
2. **Service Layer Pattern**: Business logic separation
3. **DTO Pattern**: Data Transfer Objects for API communication
4. **Factory Pattern**: Object creation
5. **Strategy Pattern**: Algorithm encapsulation
6. **Dependency Injection**: Spring's IoC container

## 🛠️ Technology Stack

- **Framework**: Spring Boot 4.0.0
- **Language**: Java 17
- **Database**: MySQL
- **ORM**: Spring Data JPA (Hibernate)
- **Build Tool**: Maven
- **Additional**: Lombok, Spring Security, Redis

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- MySQL database named `bookmyshow_dec16`

## 🚀 Getting Started

### 1. Database Setup

Create a MySQL database:
```sql
CREATE DATABASE bookmyshow_dec16;
```

### 2. Configure Database

Update `src/main/resources/application.properties` if needed:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bookmyshow_dec16
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Build the Application

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:
```bash
java -jar target/BookMyShow-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

## 📚 API Documentation

Complete API documentation is available in [API_DOCUMENTATION.md](API_DOCUMENTATION.md)

### Quick API Overview

#### Admin Endpoints (`/api/admin`)
- `POST /region` - Add a new region
- `POST /theater` - Add a new theater
- `POST /screen` - Add a new screen
- `POST /seat` - Add a new seat
- `POST /movie` - Add a new movie
- `POST /show` - Add a new show
- `POST /user` - Add a new user

#### User Endpoints (`/api/user`)
- `POST /login` - User authentication

#### Booking Endpoints (`/api/booking`)
- `GET /movies` - Get all movies
- `GET /shows/{movieName}` - Get shows for a movie
- `POST /reserve` - Reserve a booking

## 🧪 Testing the API

### Using cURL

**Add a Region:**
```bash
curl -X POST http://localhost:8080/api/admin/region \
  -H "Content-Type: application/json" \
  -d '{"name": "Mumbai"}'
```

**Add a Theater:**
```bash
curl -X POST http://localhost:8080/api/admin/theater \
  -H "Content-Type: application/json" \
  -d '{"theater_name": "PVR Cinemas", "region_name": "Mumbai"}'
```

**Get All Movies:**
```bash
curl -X GET http://localhost:8080/api/booking/movies
```

**User Login:**
```bash
curl -X POST http://localhost:8080/api/user/login \
  -H "Content-Type: application/json" \
  -d '{"email": "user@example.com", "password": "password123"}'
```

### Using Postman

1. Import the API endpoints into Postman
2. Set base URL: `http://localhost:8080`
3. Set Content-Type header: `application/json`
4. Use the request bodies from API_DOCUMENTATION.md

### Using Browser (for GET requests)

- View all movies: `http://localhost:8080/api/booking/movies`
- View shows for a movie: `http://localhost:8080/api/booking/shows/Inception`

## 📁 Project Structure

```
BookMyShow/
├── src/
│   ├── main/
│   │   ├── java/org/vasanth/bookmyshow/
│   │   │   ├── controllers/       # REST Controllers
│   │   │   │   ├── AdminController.java
│   │   │   │   ├── BookingController.java
│   │   │   │   └── UserController.java
│   │   │   ├── services/          # Business Logic
│   │   │   ├── repositories/      # Data Access
│   │   │   ├── models/            # Entity Classes
│   │   │   ├── DTOs/              # Data Transfer Objects
│   │   │   └── Exceptions/        # Custom Exceptions
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── README.md
└── API_DOCUMENTATION.md
```

## 🔒 Security Configuration

### Development Mode (Current Setup)
- **Authentication**: Disabled for easy testing
- **CSRF Protection**: Disabled for REST API
- **Configuration**: See `SecurityConfig.java`
- All endpoints are publicly accessible without authentication

### Production Recommendations
Before deploying to production, implement:
- ✅ JWT token-based authentication
- ✅ OAuth2 integration
- ✅ Role-based access control (RBAC)
- ✅ Secure admin endpoints with proper authorization
- ✅ Password hashing with BCrypt
- ✅ HTTPS/TLS encryption
- ✅ Rate limiting and API throttling
- ✅ Input validation and sanitization

## 📝 Response Format

All API responses follow a consistent format:

**Success Response:**
```json
{
  "data": { ... },
  "responseStatus": "SUCCESS",
  "message": ""
}
```

**Error Response:**
```json
{
  "responseStatus": "FAILURE",
  "message": "Error description"
}
```

## 🐛 Troubleshooting

### Database Connection Issues
- Ensure MySQL is running
- Verify database credentials in `application.properties`
- Check if the database `bookmyshow_dec16` exists

### Port Already in Use
If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

### Build Failures
```bash
mvn clean install -U
```

## 📄 License

This project is created for educational purposes.

## 👨‍💻 Author

Vasanth Reddy Kalluru

## 🤝 Contributing

This is a learning project. Feel free to fork and experiment!

---

**Note**: This application is designed as a REST web server and can be submitted as a complete REST API project demonstrating various design patterns and Spring Boot best practices.
