package com.lld.parkinglot.model;

import com.lld.parkinglot.enums.VehicleType;

public class Bike extends Vehicle {
    public Bike(String regNo) {
        super(regNo, VehicleType.BIKE);
    }
}
