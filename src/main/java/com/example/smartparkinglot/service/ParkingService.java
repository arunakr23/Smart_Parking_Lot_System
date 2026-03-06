package com.example.smartparkinglot.service;

import com.example.smartparkinglot.model.ParkingSpot;
import com.example.smartparkinglot.model.ParkingTicket;
import com.example.smartparkinglot.model.Vehicle;
import com.example.smartparkinglot.model.VehicleType;
import com.example.smartparkinglot.repository.ParkingSpotRepository;
import com.example.smartparkinglot.repository.ParkingTicketRepository;
import com.example.smartparkinglot.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class ParkingService {

    private final VehicleRepository vehicleRepository;
    private final ParkingSpotRepository parkingSpotRepository;
    private final ParkingTicketRepository parkingTicketRepository;

    public ParkingService(VehicleRepository vehicleRepository,  ParkingSpotRepository parkingSpotRepository, ParkingTicketRepository parkingTicketRepository) {
        this.vehicleRepository = vehicleRepository;
        this.parkingSpotRepository = parkingSpotRepository;
        this.parkingTicketRepository = parkingTicketRepository;
    }

    @Transactional
    public String checkIn(String vehicleNumber, VehicleType type){
        //saving vehicle if not exist
        Vehicle vehicle = vehicleRepository.findByVehicleNumber(vehicleNumber)
                                            .orElseGet(()-> {
                                                Vehicle v = new Vehicle();
                                                v.setVehicleNumber(vehicleNumber);
                                                v.setType(type);
                                                return vehicleRepository.save(v);
                                            });

        // Find available spot
        ParkingSpot spot = parkingSpotRepository
                .findFirstByTypeAndAvailableTrue(type)
                .orElseThrow(() -> new RuntimeException("No available spot"));

        // Mark spot as occupied
        spot.setAvailable(false);
        parkingSpotRepository.save(spot);

        // Create ticket
        ParkingTicket ticket = new ParkingTicket();
        ticket.setVehicle(vehicle);
        ticket.setParkingSpot(spot);
        ticket.setEntryTime(LocalDateTime.now());

        parkingTicketRepository.save(ticket);

        return "Vehicle parked at Floor " + spot.getFloorNumber() +
                ", Spot " + spot.getSpotNumber();
    }

    @Transactional
    public double checkOut(String vehicleNumber) {

        ParkingTicket ticket = parkingTicketRepository
                .findByVehicle_VehicleNumberAndExitTimeIsNull(vehicleNumber)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        ticket.setExitTime(LocalDateTime.now());

        // Calculate duration in hours
        long hours = Duration.between(ticket.getEntryTime(),
                ticket.getExitTime()).toHours();

        if (hours == 0) hours = 1; // minimum 1 hour charge

        double rate = getRate(ticket.getVehicle().getType());

        double fee = hours * rate;
        ticket.setFee(fee);

        // Free the parking spot
        ParkingSpot spot = ticket.getParkingSpot();
        spot.setAvailable(true);
        parkingSpotRepository.save(spot);

        parkingTicketRepository.save(ticket);

        return fee;
    }

    private double getRate(VehicleType type) {
        switch (type) {
            case MOTORCYCLE:
                return 10;
            case CAR:
                return 20;
            case BUS:
                return 50;
            default:
                return 20;
        }
    }
}


