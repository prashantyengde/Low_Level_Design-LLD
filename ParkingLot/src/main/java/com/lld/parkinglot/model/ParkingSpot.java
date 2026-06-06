package com.lld.parkinglot.model;

import com.lld.parkinglot.enums.SpotType;

public class ParkingSpot {
    private final String   spotId;
    private final SpotType type;
    private boolean        isFree;
    private Vehicle        parkedVehicle;

    public ParkingSpot(String spotId, SpotType type) {
        this.spotId = spotId;
        this.type   = type;
        this.isFree = true;
    }

    public String   getSpotId()         { return spotId; }
    public SpotType getType()           { return type; }
    public boolean  isFree()            { return isFree; }
    public Vehicle  getParkedVehicle()  { return parkedVehicle; }

    public void assignVehicle(Vehicle v) {
        this.parkedVehicle = v;
        this.isFree        = false;
    }

    public void removeVehicle() {
        this.parkedVehicle = null;
        this.isFree        = true;
    }
}
