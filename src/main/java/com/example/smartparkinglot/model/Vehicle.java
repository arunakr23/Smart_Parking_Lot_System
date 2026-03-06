package com.example.smartparkinglot.model;

import jakarta.persistence.*;

@Entity //@Entity tells JPA that this class represents a database table.
public class Vehicle {

    @Id //@Id marks primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //@GeneratedValue auto generates id
    private Long id;

    private String vehicleNumber;

    @Enumerated(EnumType.STRING) //@Enumerated stores enum as String in DB
    private VehicleType type;

    //Getters & Setters
    public Long getID(){

        return id;
    }

    public VehicleType getType(){

        return type;
    }

    public String getVehicleNumber(){

        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber){

        this.vehicleNumber = vehicleNumber;
    }

    public void setType(VehicleType type){

        this.type = type;
    }
}
