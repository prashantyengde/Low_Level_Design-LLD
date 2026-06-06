package com.lld.parkinglot.model;

import com.lld.parkinglot.enums.SpotType;
import com.lld.parkinglot.enums.VehicleType;

import java.util.ArrayList;
import java.util.List;

public class Floor {
    private final int              floorNo;
    private final List<ParkingSpot> spots;

    public Floor(int floorNo) {
        this.floorNo = floorNo;
        this.spots   = new ArrayList<>();
    }

    public int              getFloorNo() { return floorNo; }
    public List<ParkingSpot> getSpots()  { return spots; }

    public void addSpot(ParkingSpot spot) { spots.add(spot); }

    /** Returns first available spot matching vehicle type, or null. */
    public ParkingSpot getFreeSpot(VehicleType vehicleType) {
        SpotType required = mapToSpotType(vehicleType);
        return spots.stream()
                .filter(s -> s.isFree() && s.getType() == required)
                .findFirst()
                .orElse(null);
    }

    private SpotType mapToSpotType(VehicleType type) {
        switch (type) {
            case CAR:   return SpotType.CAR;
            case BIKE:  return SpotType.BIKE;
            case TRUCK: return SpotType.TRUCK;
            default:    throw new IllegalArgumentException("Unknown VehicleType: " + type);
        }
    }
}
