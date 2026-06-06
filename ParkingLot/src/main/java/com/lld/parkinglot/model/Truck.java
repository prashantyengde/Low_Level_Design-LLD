package com.lld.parkinglot.model;

import com.lld.parkinglot.enums.VehicleType;

public class Truck extends Vehicle {
    public Truck(String regNo) {
        super(regNo, VehicleType.TRUCK);
    }
}
