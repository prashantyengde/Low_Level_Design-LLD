package com.lld.parkinglot.model;

import com.lld.parkinglot.enums.VehicleType;

public class Car extends Vehicle {
    public Car(String regNo) {
        super(regNo, VehicleType.CAR);
    }
}
