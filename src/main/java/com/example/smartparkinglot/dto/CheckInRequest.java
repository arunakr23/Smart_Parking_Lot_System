package com.example.smartparkinglot.dto;

import com.example.smartparkinglot.model.VehicleType;

/*
DTO (Data Transfer Object): Instead of sending raw parameters in URL, we send a JSON body from client.

Example JSON:
{
   "vehicleNumber":"KA01AB1234",
   "type":"CAR"
}
*/
public class CheckInRequest {

    private String vehicleNumber;
    private VehicleType type;

    //getters & setters
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }
}
