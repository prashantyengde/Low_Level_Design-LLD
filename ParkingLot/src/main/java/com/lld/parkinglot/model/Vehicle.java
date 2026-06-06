package com.lld.parkinglot.model;

import com.lld.parkinglot.enums.VehicleType;

public abstract class Vehicle {
    private final String regNo;
    private final VehicleType type;

    public Vehicle(String regNo, VehicleType type) {
        this.regNo = regNo;
        this.type  = type;
    }

    public String      getRegNo() { return regNo; }
    public VehicleType getType()  { return type; }

    @Override
    public String toString() { return regNo + "(" + type + ")"; }
}
