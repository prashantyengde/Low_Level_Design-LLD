package lld.parkingslot.exception;

 // ========== CUSTOM EXCEPTIONS ==========

public class ParkingFullException extends RuntimeException {
   public ParkingFullException(String vehicleType) {
       super("Parking full — no free spot available for: " + vehicleType);
   }
}