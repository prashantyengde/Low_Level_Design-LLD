package lld.parkingslot.model;

// ========== TICKET ==========

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
   private String ticketId;
   private Vehicle vehicle;
   private ParkingSpot spot;
   private LocalDateTime entryTime;
   private LocalDateTime exitTime;

   public Ticket(Vehicle vehicle, ParkingSpot spot) {
       this.ticketId = UUID.randomUUID().toString();
       this.vehicle = vehicle;
       this.spot = spot;
       this.entryTime = LocalDateTime.now();
   }

   public String getTicketId() { return ticketId; }
   public Vehicle getVehicle() { return vehicle; }
   public ParkingSpot getSpot() { return spot; }
   public LocalDateTime getEntryTime() { return entryTime; }

   public void setExitTime(LocalDateTime exitTime) {
       this.exitTime = exitTime;
   }

   public LocalDateTime getExitTime() { return exitTime; }

   @Override
   public String toString() {
       return "Ticket[" + ticketId + "] | Vehicle: " + vehicle.getRegNo()
               + " | Spot: " + spot.getSpotId()
               + " | Entry: " + entryTime;
   }
}