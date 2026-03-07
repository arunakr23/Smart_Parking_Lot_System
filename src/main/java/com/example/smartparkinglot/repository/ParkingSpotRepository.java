package com.example.smartparkinglot.repository;

import com.example.smartparkinglot.model.ParkingSpot;
import com.example.smartparkinglot.model.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {
    Optional<ParkingSpot> findFirstByTypeAndAvailableTrue(VehicleType type);
}
