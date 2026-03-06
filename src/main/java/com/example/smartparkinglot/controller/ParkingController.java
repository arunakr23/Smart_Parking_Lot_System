package com.example.smartparkinglot.controller;

import com.example.smartparkinglot.dto.CheckInRequest;
import com.example.smartparkinglot.dto.CheckOutRequest;
import com.example.smartparkinglot.model.ParkingSpot;
import com.example.smartparkinglot.repository.ParkingSpotRepository;
import com.example.smartparkinglot.service.ParkingService;
import org.springframework.web.bind.annotation.*;
import com.example.smartparkinglot.model.VehicleType;

import java.util.List;

/*
@RestController- Marks this class as REST API controller
Spring will automatically convert responses into JSON
*/

@RestController
@RequestMapping("/parking")
public class ParkingController {

    private final ParkingService parkingService;
    private final ParkingSpotRepository parkingSpotRepository;

    public ParkingController(ParkingService parkingService,  ParkingSpotRepository parkingSpotRepository) {
        this.parkingService = parkingService;
        this.parkingSpotRepository = parkingSpotRepository;
    }

    /*
    checkIn API- Vehicle enters parking lot
    JSON request body will be converted to CheckInRequest object
     */

    @PostMapping("/checkin")
    public String checkIn(@RequestBody CheckInRequest checkInRequest) {

        return parkingService.checkIn(checkInRequest.getVehicleNumber(), checkInRequest.getType());
    }

    //checkOut API - Vehicle exits parking lot

    @PostMapping("/checkout")
    public Double checkOut(@RequestBody CheckOutRequest checkOutRequest) {

        return parkingService.checkOut(checkOutRequest.getVehicleNumber());
    }

    //Shows all parking spots and availability
    @GetMapping("/spots")
    public List<ParkingSpot> getSpots() {
        return parkingSpotRepository.findAll();
    }
}
