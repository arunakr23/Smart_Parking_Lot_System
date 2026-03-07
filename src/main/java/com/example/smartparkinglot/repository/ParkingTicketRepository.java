package com.example.smartparkinglot.repository;

import com.example.smartparkinglot.model.ParkingTicket;
import com.example.smartparkinglot.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {
    Optional<ParkingTicket> findByVehicle_VehicleNumberAndExitTimeIsNull(String vehicleNumber);
}
