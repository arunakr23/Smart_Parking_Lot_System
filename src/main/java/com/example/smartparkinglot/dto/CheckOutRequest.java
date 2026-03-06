package com.example.smartparkinglot.dto;

/*
This class represents checkout request body

Example JSON:
{
   "vehicleNumber":"KA01AB1234"
}
*/

import com.example.smartparkinglot.model.VehicleType;

public class CheckOutRequest {

    private String vehicleNumber;

    //getter & setter
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
}
