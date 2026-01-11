# BookMyShow REST API - Quick Start Guide

## 🚀 Start the Server

```bash
mvn spring-boot:run
```

**Server will start at:** `http://localhost:8080`

---

## 🧪 Quick Test Commands

### 1. Get All Movies
```bash
curl http://localhost:8080/api/booking/movies
```

### 2. Create a Region
```bash
curl -X POST http://localhost:8080/api/admin/region \
  -H "Content-Type: application/json" \
  -d '{"name": "Delhi"}'
```

### 3. Create a Theater
```bash
curl -X POST http://localhost:8080/api/admin/theater \
  -H "Content-Type: application/json" \
  -d '{"theater_name": "INOX", "region_name": "Mumbai"}'
```

### 4. User Login
```bash
curl -X POST http://localhost:8080/api/user/login \
  -H "Content-Type: application/json" \
  -d '{"email": "vasanth@gmail.com", "password": "password"}'
```

### 5. Get Shows for a Movie
```bash
curl http://localhost:8080/api/booking/shows/Mahavatar%20Narasimha
```

---

## 📋 All Endpoints at a Glance

| Method | Endpoint | Description |
|--------|----------|-------------|
| **Admin API** |
| POST | `/api/admin/region` | Create region |
| POST | `/api/admin/theater` | Create theater |
| POST | `/api/admin/screen` | Create screen |
| POST | `/api/admin/seat` | Create seat |
| POST | `/api/admin/movie` | Create movie |
| POST | `/api/admin/show` | Create show |
| POST | `/api/admin/user` | Create user |
| **User API** |
| POST | `/api/user/login` | User login |
| **Booking API** |
| GET | `/api/booking/movies` | List all movies |
| GET | `/api/booking/shows/{movieName}` | Get shows |
| POST | `/api/booking/reserve` | Reserve booking |

---

## 🎯 Pre-loaded Test Data

### Users
- **Email:** vasanth@gmail.com, **Password:** password
- **Email:** karthik@gmail.com, **Password:** password

### Regions
- Mumbai
- Bangalore

### Theaters
- PVR (Mumbai, Bangalore)
- ASIAN (Mumbai, Bangalore)

### Movies
- Sitar
- Akashvaani
- Mahavatar Narasimha
- Arjun

---

## 🛠️ Testing Tools

### Option 1: Automated Script
```bash
./test-api.sh
```

### Option 2: Postman
1. Open Postman
2. Import `BookMyShow-Postman-Collection.json`
3. Test all endpoints!

### Option 3: Browser (GET requests only)
- Movies: http://localhost:8080/api/booking/movies
- Shows: http://localhost:8080/api/booking/shows/Sitar

---

## 📚 Documentation Files

- **README.md** - Complete project documentation
- **API_DOCUMENTATION.md** - Detailed API reference
- **DEPLOYMENT_GUIDE.md** - Testing & deployment guide
- **CONVERSION_SUMMARY.md** - What was changed
- **QUICK_START.md** - This file

---

## ⚡ Common Commands

### Build the project
```bash
mvn clean install
```

### Run tests
```bash
mvn test
```

### Create JAR file
```bash
mvn clean package
```

### Run JAR file
```bash
java -jar target/BookMyShow-0.0.1-SNAPSHOT.jar
```

### Stop the server
```bash
# Press Ctrl+C in the terminal
# Or kill the process:
pkill -f "spring-boot:run"
```

---

## 🎉 You're All Set!

Your REST API is ready to use. Start testing and enjoy! 🚀

For detailed information, see:
- Full API docs: `API_DOCUMENTATION.md`
- Deployment guide: `DEPLOYMENT_GUIDE.md`
