# Smart Parking Lot System

A simple backend system built using **Java Spring Boot** that simulates a **Smart Parking Lot**.  
The system allows vehicles to check-in, check-out, automatically allocate parking spots, and calculate parking fees.

---

# Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- H2 In-Memory Database
- Gradle
- REST APIs

---

# Project Structure

src/main/java/com/example/smartparkinglot

controller
- ParkingController.java

service
- ParkingService.java

repository
- ParkingSpotRepository.java
- ParkingTicketRepository.java
- VehicleRepository.java

model
- ParkingSpot.java
- ParkingTicket.java
- Vehicle.java
- VehicleType.java

main
- SmartParkingLotApplication.java

---

# How to Run the Project

## 1. Open Project in IntelliJ

1. Open IntelliJ IDEA
2. Click **Open**
3. Select the project folder
4. Wait for Gradle to download dependencies

---

## 2. Run the Application

Run the main class:

SmartParkingLotApplication.java

Server will start at:

http://localhost:8080

---

# H2 Database Console

Open browser:

http://localhost:8080/h2-console

Login with:

JDBC URL: jdbc:h2:mem:testdb  
Username: aruna
Password: aruna

Example SQL query:

SELECT * FROM PARKING_SPOT;

---

# API Endpoints

## 1. Check-In Vehicle

POST /parking/checkin

Example curl request:

curl -X POST http://localhost:8080/parking/checkin -H "Content-Type: application/json" -d "{\"vehicleNumber\":\"KA01AB1234\",\"type\":\"CAR\"}"

Example response:

Vehicle parked at Floor 1, Spot 1

---

## 2. Check-Out Vehicle

POST /parking/checkout

Example curl request:

curl -X POST http://localhost:8080/parking/checkout -H "Content-Type: application/json" -d "{\"vehicleNumber\":\"KA01AB1234\"}"

Example response:

20.0

(This is the parking fee)

---

## 3. View All Parking Spots

GET /parking/spots

Example curl request:

curl http://localhost:8080/parking/spots

Example response:

[
{
"id":1,
"floorNumber":1,
"spotNumber":1,
"type":"CAR",
"available":true
}
]

---

# How the System Works

1. A vehicle enters the parking lot.
2. System searches for an available parking spot.
3. A parking ticket is created.
4. When vehicle exits:
    - Exit time is recorded
    - Parking duration is calculated
    - Parking fee is calculated
    - Spot becomes available again

---

