package com.example.smartparkinglot.repository;

import com.example.smartparkinglot.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//JpaRepository provides CRUD operations
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    Optional<Vehicle> findByVehicleNumber(String vehicleNumber);
}
