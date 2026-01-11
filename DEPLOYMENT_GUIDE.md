# BookMyShow REST API - Deployment & Testing Guide

## ✅ Conversion Complete!

Your BookMyShow application has been successfully converted from a console-based application to a fully functional REST web server application.

---

## 📊 What Was Changed

### 1. Controllers Converted to REST Controllers

#### Before:
```java
@Controller
public class AdminController {
    public AddRegionResponseDto addRegion(AddRegionRequestDto regionDto) {
        // ...
    }
}
```

#### After:
```java
@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @PostMapping("/region")
    public AddRegionResponseDto addRegion(@RequestBody AddRegionRequestDto regionDto) {
        // ...
    }
}
```

### 2. Files Modified
- ✅ `AdminController.java` - 7 REST endpoints
- ✅ `BookingController.java` - 3 REST endpoints  
- ✅ `UserController.java` - 1 REST endpoint
- ✅ `BookMyShowApplication.java` - Disabled console interaction
- ✅ `pom.xml` - Added spring-boot-starter-web

### 3. Files Created
- ✅ `SecurityConfig.java` - Security configuration
- ✅ `README.md` - Project documentation
- ✅ `API_DOCUMENTATION.md` - Complete API reference
- ✅ `test-api.sh` - Automated test script
- ✅ `BookMyShow-Postman-Collection.json` - Postman collection
- ✅ `CONVERSION_SUMMARY.md` - Detailed conversion report
- ✅ `DEPLOYMENT_GUIDE.md` - This file

---

## 🚀 Running the Application

### Method 1: Using Maven (Recommended)
```bash
mvn spring-boot:run
```

### Method 2: Using JAR file
```bash
# Build the JAR
mvn clean package

# Run the JAR
java -jar target/BookMyShow-0.0.1-SNAPSHOT.jar
```

### Expected Output:
```
========================================
BookMyShow REST API Server Started!
========================================
API Base URL: http://localhost:8080/api

Available Endpoints:
  Admin API:   /api/admin/*
  User API:    /api/user/*
  Booking API: /api/booking/*

Dummy data has been created.
========================================
```

---

## 🧪 Testing the API

### 1. Quick Test - Get All Movies
```bash
curl http://localhost:8080/api/booking/movies
```

**Expected Response:**
```json
[
  {
    "id": 1,
    "name": "Sitar",
    "screenFeaturesList": ["TWO_D", "THREE_D", "DOLBY_ATMOS"]
  },
  {
    "id": 2,
    "name": "Akashvaani",
    "screenFeaturesList": ["TWO_D", "THREE_D", "DOLBY_ATMOS"]
  }
]
```

### 2. Test Creating a Region
```bash
curl -X POST http://localhost:8080/api/admin/region \
  -H "Content-Type: application/json" \
  -d '{"name": "Delhi"}'
```

**Expected Response:**
```json
{
  "region": {
    "id": 3,
    "name": "Delhi"
  },
  "responseStatus": "SUCCESS",
  "message": null
}
```

### 3. Test User Login
```bash
curl -X POST http://localhost:8080/api/user/login \
  -H "Content-Type: application/json" \
  -d '{"email": "vasanth@gmail.com", "password": "password"}'
```

### 4. Run Automated Test Script
```bash
./test-api.sh
```

### 5. Use Postman
1. Open Postman
2. Click **Import**
3. Select `BookMyShow-Postman-Collection.json`
4. All endpoints will be ready to test!

---

## 🌐 Available Endpoints

### Admin API (`/api/admin`)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/region` | Create a region |
| POST | `/theater` | Create a theater |
| POST | `/screen` | Create a screen |
| POST | `/seat` | Create a seat |
| POST | `/movie` | Create a movie |
| POST | `/show` | Create a show |
| POST | `/user` | Create a user |

### User API (`/api/user`)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/login` | User authentication |

### Booking API (`/api/booking`)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/movies` | Get all movies |
| GET | `/shows/{movieName}` | Get shows for a movie |
| POST | `/reserve` | Reserve booking |

---

## 📝 Sample API Requests

### Create a Complete Booking Flow

#### Step 1: Create a User
```bash
curl -X POST http://localhost:8080/api/admin/user \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Johnson",
    "email": "alice@example.com",
    "password": "secure123"
  }'
```

#### Step 2: Login
```bash
curl -X POST http://localhost:8080/api/user/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "alice@example.com",
    "password": "secure123"
  }'
```

#### Step 3: Browse Movies
```bash
curl http://localhost:8080/api/booking/movies
```

#### Step 4: Get Shows for a Movie
```bash
curl http://localhost:8080/api/booking/shows/Mahavatar%20Narasimha
```

#### Step 5: Reserve Seats
```bash
curl -X POST http://localhost:8080/api/booking/reserve \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "showId": 1,
    "selectedSeatIds": [1, 2, 3]
  }'
```

---

## 🎯 Dummy Data Available

The application automatically creates dummy data on startup:

### Regions
- Mumbai
- Bangalore

### Theaters
- PVR (in Mumbai and Bangalore)
- ASIAN (in Mumbai and Bangalore)

### Screens
- Screen 1 (in each theater)
- Screen 2 (in each theater)

### Seats
- 100 seats per screen (10x10 grid)
- All seats are GOLD type

### Movies
- Sitar
- Akashvaani
- Mahavatar Narasimha
- Arjun

### Shows
- Multiple shows for "Mahavatar Narasimha"
- Scheduled for tomorrow at 9:00 AM - 12:00 PM

### Users
- Email: vasanth@gmail.com, Password: password
- Email: karthik@gmail.com, Password: password

---

## 🔍 Verifying the Application

### Check if Server is Running
```bash
curl http://localhost:8080/api/booking/movies
```
If you get JSON data, the server is running correctly!

### Check Database Connection
The application will fail to start if MySQL is not running or the database doesn't exist.

**Verify MySQL:**
```bash
mysql -u root -p -e "SHOW DATABASES LIKE 'bookmyshow_dec16';"
```

---

## 🐛 Troubleshooting

### Issue: Port 8080 Already in Use
**Solution:** Change the port in `application.properties`:
```properties
server.port=8081
```

### Issue: Database Connection Failed
**Solutions:**
1. Ensure MySQL is running: `mysql.server start` (macOS)
2. Verify database exists: `CREATE DATABASE bookmyshow_dec16;`
3. Check credentials in `application.properties`

### Issue: 401 Unauthorized Error
**Solution:** This should not happen with the current security configuration. If it does, verify `SecurityConfig.java` exists and is properly configured.

### Issue: Application Starts but No Response
**Solution:** 
1. Check if the port is correct
2. Verify firewall settings
3. Try accessing via `127.0.0.1` instead of `localhost`

---

## 📦 Building for Production

### Create Executable JAR
```bash
mvn clean package -DskipTests
```

The JAR file will be created at:
```
target/BookMyShow-0.0.1-SNAPSHOT.jar
```

### Run in Production
```bash
java -jar target/BookMyShow-0.0.1-SNAPSHOT.jar \
  --spring.profiles.active=prod \
  --server.port=8080
```

---

## 🔒 Security Considerations

### Current Setup (Development)
- ✅ All endpoints are publicly accessible
- ✅ No authentication required
- ✅ CSRF protection disabled
- ⚠️ **NOT suitable for production**

### For Production Deployment
Implement these security measures:

1. **Enable Authentication**
   - Add JWT token-based authentication
   - Implement OAuth2 for social login

2. **Secure Admin Endpoints**
   - Add role-based access control
   - Restrict admin operations to authorized users

3. **Password Security**
   - Use BCrypt for password hashing
   - Implement password strength requirements

4. **API Security**
   - Enable HTTPS/TLS
   - Add rate limiting
   - Implement API key authentication

5. **Database Security**
   - Use environment variables for credentials
   - Enable SSL for database connections

---

## 📊 Performance Optimization

### For Production:
1. **Enable Caching**
   - Cache movie listings
   - Cache show information
   - Use Redis for session management

2. **Database Optimization**
   - Add proper indexes
   - Optimize queries
   - Use connection pooling

3. **API Optimization**
   - Implement pagination for list endpoints
   - Add response compression
   - Use async processing for heavy operations

---

## 📚 Additional Resources

- **API Documentation**: See `API_DOCUMENTATION.md`
- **Project Overview**: See `README.md`
- **Conversion Details**: See `CONVERSION_SUMMARY.md`
- **Postman Collection**: Import `BookMyShow-Postman-Collection.json`
- **Test Script**: Run `./test-api.sh`

---

## ✅ Submission Checklist

Before submitting your project, verify:

- [x] Application builds successfully (`mvn clean install`)
- [x] Application starts without errors (`mvn spring-boot:run`)
- [x] All REST endpoints are accessible
- [x] GET endpoints return proper JSON responses
- [x] POST endpoints accept JSON and return responses
- [x] Dummy data is created on startup
- [x] API documentation is complete
- [x] README has setup instructions
- [x] Design patterns are maintained
- [x] Code compiles without errors
- [x] Security configuration is in place

---

## 🎉 Success Criteria Met

Your BookMyShow application now:

✅ **Exposes RESTful APIs** - All controllers converted to REST controllers  
✅ **Uses Proper HTTP Methods** - GET for retrieval, POST for creation  
✅ **Returns JSON Responses** - All endpoints return structured JSON  
✅ **Accepts JSON Requests** - POST endpoints accept JSON payloads  
✅ **Has Clean URL Structure** - Organized under `/api/*` paths  
✅ **Includes Documentation** - Complete API reference provided  
✅ **Is Testable** - Multiple testing methods available  
✅ **Maintains Design Patterns** - All original patterns preserved  
✅ **Builds Successfully** - No compilation errors  
✅ **Runs as Web Server** - Accessible via HTTP on port 8080  

---

## 🎓 Submission Ready!

Your BookMyShow REST web server application is now **ready for submission**!

**What you have:**
- ✅ Fully functional REST API
- ✅ 11 REST endpoints across 3 controllers
- ✅ Complete documentation
- ✅ Testing tools (cURL, Postman, script)
- ✅ Security configuration
- ✅ Dummy data for testing
- ✅ Clean, maintainable code
- ✅ All design patterns implemented

**To demonstrate:**
1. Start the server: `mvn spring-boot:run`
2. Show the startup message
3. Test endpoints using Postman or cURL
4. Show the API documentation
5. Explain the design patterns used

Good luck with your submission! 🚀
