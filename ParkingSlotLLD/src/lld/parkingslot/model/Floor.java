package lld.parkingslot.model;
import lld.parkingslot.enums.*;
//========== FLOOR ==========

import java.util.ArrayList;
import java.util.List;

public class Floor {
 private int floorNo;
 private List<ParkingSpot> spots;

 public Floor(int floorNo) {
     this.floorNo = floorNo;
     this.spots = new ArrayList<>();
 }

 public void addSpot(ParkingSpot spot) {
     spots.add(spot);
 }

 public int getFloorNo() { return floorNo; }

 // Returns first free spot matching vehicle type
 public ParkingSpot getFreeSpot(VehicleType vehicleType) {
     SpotType required = mapVehicleTypeToSpotType(vehicleType);
     for (ParkingSpot spot : spots) {
         if (spot.isFree() && spot.getType() == required) {
             return spot;
         }
     }
     return null;
 }

 private SpotType mapVehicleTypeToSpotType(VehicleType vehicleType) {
     switch (vehicleType) {
         case CAR:   return SpotType.CAR;
         case BIKE:  return SpotType.BIKE;
         case TRUCK: return SpotType.TRUCK;
         default:    throw new IllegalArgumentException("Unknown vehicle type");
     }
 }

 public List<ParkingSpot> getSpots() { return spots; }
}