package com.example.smartparkinglot.config;

import com.example.smartparkinglot.model.ParkingSpot;
import com.example.smartparkinglot.model.VehicleType;
import com.example.smartparkinglot.repository.ParkingSpotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ParkingSpotRepository parkingSpotRepository;

    public DataLoader(ParkingSpotRepository parkingSpotRepository) {
        this.parkingSpotRepository = parkingSpotRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (parkingSpotRepository.count () == 0) {
            for (int i =1; i<=5; i++) {
                ParkingSpot parkingSpot = new ParkingSpot();
                parkingSpot.setFloorNumber(1);
                parkingSpot.setSpotNumber(i);
                parkingSpot.setType(VehicleType.CAR);
                parkingSpot.setAvailable(true);
                parkingSpotRepository.save(parkingSpot);

            }

        }
    }
}
