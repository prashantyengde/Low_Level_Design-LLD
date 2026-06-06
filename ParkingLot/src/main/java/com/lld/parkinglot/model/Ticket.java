package com.lld.parkinglot.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private final String        ticketId;
    private final Vehicle       vehicle;
    private final ParkingSpot   spot;
    private final LocalDateTime entryTime;
    private       LocalDateTime exitTime;

    public Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.ticketId  = UUID.randomUUID().toString();
        this.vehicle   = vehicle;
        this.spot      = spot;
        this.entryTime = LocalDateTime.now();
    }

    public String        getTicketId()  { return ticketId; }
    public Vehicle       getVehicle()   { return vehicle; }
    public ParkingSpot   getSpot()      { return spot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime()  { return exitTime; }

    public void setExitTime(LocalDateTime exitTime) { this.exitTime = exitTime; }

    @Override
    public String toString() {
        return "Ticket[" + ticketId.substring(0, 8) + "...]"
             + " | Vehicle: " + vehicle.getRegNo()
             + " | Spot: "    + spot.getSpotId()
             + " | Entry: "   + entryTime;
    }
}
