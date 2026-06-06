package lld.parkingslot.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import lld.parkingslot.exception.*;

//========== PARKING LOT (Singleton) ==========

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
 
public class ParkingLot {
 
    // Singleton — volatile for thread safety
    private static volatile ParkingLot instance;
 
    private final String              name;
    private final List<Floor>         floors;
    private final Map<String, Ticket> activeTickets; // ticketId -> Ticket
 
    private ParkingLot(String name) {
        this.name          = name;
        this.floors        = new ArrayList<>();
        this.activeTickets = new HashMap<>();
    }
 
    // Double-checked locking — thread safe Singleton
    public static ParkingLot getInstance(String name) {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = new ParkingLot(name);
                }
            }
        }
        return instance;
    }
 
    // Package-private — for unit testing only, never call in production
    static void resetInstance() {
        instance = null;
    }
 
    public void addFloor(Floor floor) {
        floors.add(floor);
    }
 
    /**
     * Parks vehicle and returns Optional<Ticket>.
     * Returns Optional.empty() if no spot available.
     * Caller decides what to do — no crash, no hidden exception.
     */
    public Optional<Ticket> parkVehicle(Vehicle vehicle) {
        for (Floor floor : floors) {
            ParkingSpot spot = floor.getFreeSpot(vehicle.getType());
            if (spot != null) {
                spot.assignVehicle(vehicle);
                Ticket ticket = new Ticket(vehicle, spot);
                activeTickets.put(ticket.getTicketId(), ticket);
                System.out.println("[PARKED]   " + ticket);
                return Optional.of(ticket);
            }
        }
        // No spot found — return empty instead of crashing
        System.out.println("[FULL] No spot available for: " + vehicle.getType());
        return Optional.empty();
    }
 
    /**
     * Parks vehicle and throws ParkingFullException if no spot.
     * Use this when caller MUST have a ticket or fail fast.
     */
    public Ticket parkVehicleOrThrow(Vehicle vehicle) {
        return parkVehicle(vehicle)
                .orElseThrow(() -> new ParkingFullException(vehicle.getType().name()));
    }
 
    // Unpark vehicle → frees spot, removes ticket
    public void unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            throw new InvalidTicketException(ticketId);
        }
        ticket.setExitTime(LocalDateTime.now());
        ticket.getSpot().removeVehicle();
        activeTickets.remove(ticketId);
        System.out.println("[UNPARKED] Spot freed: " + ticket.getSpot().getSpotId()
                + " | Vehicle: " + ticket.getVehicle().getRegNo());
    }
 
    public void displayStatus() {
        System.out.println("\n=== " + name + " Status ===");
        for (Floor floor : floors) {
            System.out.println("Floor " + floor.getFloorNo() + ":");
            for (ParkingSpot spot : floor.getSpots()) {
                System.out.println("  Spot " + spot.getSpotId()
                        + " [" + spot.getType() + "] -> "
                        + (spot.isFree() ? "FREE" : "OCCUPIED (" + spot.getParkedVehicle().getRegNo() + ")"));
            }
        }
        System.out.println();
    }
}