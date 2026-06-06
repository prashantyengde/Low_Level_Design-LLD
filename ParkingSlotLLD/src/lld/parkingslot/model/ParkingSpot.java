package lld.parkingslot.model;
import lld.parkingslot.enums.*;

//========== PARKING SPOT ==========

public class ParkingSpot {
 private String spotId;
 private SpotType type;
 private boolean isFree;
 private Vehicle parkedVehicle;

 public ParkingSpot(String spotId, SpotType type) {
     this.spotId = spotId;
     this.type = type;
     this.isFree = true;
 }

 public boolean isFree() { return isFree; }
 public SpotType getType() { return type; }
 public String getSpotId() { return spotId; }

 public void assignVehicle(Vehicle v) {
     this.parkedVehicle = v;
     this.isFree = false;
 }

 public void removeVehicle() {
     this.parkedVehicle = null;
     this.isFree = true;
 }

 public Vehicle getParkedVehicle() { return parkedVehicle; }
}
