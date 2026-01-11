#!/bin/bash

# BookMyShow REST API Test Script
# This script demonstrates how to test the REST API endpoints

BASE_URL="http://localhost:8080/api"

echo "======================================"
echo "BookMyShow REST API Test Script"
echo "======================================"
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Function to print section headers
print_header() {
    echo -e "${BLUE}========================================${NC}"
    echo -e "${BLUE}$1${NC}"
    echo -e "${BLUE}========================================${NC}"
}

# Function to print test name
print_test() {
    echo -e "${GREEN}Test: $1${NC}"
}

# Test 1: Add Region
print_header "ADMIN TESTS"
print_test "Add Region - Mumbai"
curl -X POST "$BASE_URL/admin/region" \
  -H "Content-Type: application/json" \
  -d '{"name": "Mumbai"}' \
  -w "\n\n"

sleep 1

# Test 2: Add Theater
print_test "Add Theater - PVR Cinemas"
curl -X POST "$BASE_URL/admin/theater" \
  -H "Content-Type: application/json" \
  -d '{"theater_name": "PVR Cinemas", "region_name": "Mumbai"}' \
  -w "\n\n"

sleep 1

# Test 3: Add Screen
print_test "Add Screen - Screen 1"
curl -X POST "$BASE_URL/admin/screen" \
  -H "Content-Type: application/json" \
  -d '{"screen_name": "Screen 1", "theater_name": "PVR Cinemas"}' \
  -w "\n\n"

sleep 1

# Test 4: Add Movie
print_test "Add Movie - Inception"
curl -X POST "$BASE_URL/admin/movie" \
  -H "Content-Type: application/json" \
  -d '{"movieName": "Inception", "movieFeatures": ["2D", "3D", "IMAX"]}' \
  -w "\n\n"

sleep 1

# Test 5: Add User
print_test "Add User - John Doe"
curl -X POST "$BASE_URL/admin/user" \
  -H "Content-Type: application/json" \
  -d '{"name": "John Doe", "email": "john@example.com", "password": "password123"}' \
  -w "\n\n"

sleep 1

# Test 6: User Login
print_header "USER TESTS"
print_test "User Login"
curl -X POST "$BASE_URL/user/login" \
  -H "Content-Type: application/json" \
  -d '{"email": "john@example.com", "password": "password123"}' \
  -w "\n\n"

sleep 1

# Test 7: Get All Movies
print_header "BOOKING TESTS"
print_test "Get All Movies"
curl -X GET "$BASE_URL/booking/movies" \
  -H "Content-Type: application/json" \
  -w "\n\n"

sleep 1

# Test 8: Get Shows for a Movie
print_test "Get Shows for Inception"
curl -X GET "$BASE_URL/booking/shows/Inception" \
  -H "Content-Type: application/json" \
  -w "\n\n"

echo ""
echo -e "${GREEN}======================================"
echo "All tests completed!"
echo -e "======================================${NC}"
echo ""
echo "Note: Some tests may fail if:"
echo "1. The database already has the data"
echo "2. The application is not running"
echo "3. Dependencies between entities are not met"
echo ""
echo "To run the application:"
echo "  mvn spring-boot:run"
