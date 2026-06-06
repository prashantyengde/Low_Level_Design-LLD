package com.lld.parkinglot.service;

import com.lld.parkinglot.exception.InvalidTicketException;
import com.lld.parkinglot.exception.ParkingFullException;
import com.lld.parkinglot.model.Floor;
import com.lld.parkinglot.model.ParkingSpot;
import com.lld.parkinglot.model.Ticket;
import com.lld.parkinglot.model.Vehicle;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Singleton — only one ParkingLot instance exists per JVM.
 * Thread-safe via double-checked locking.
 */
public class ParkingLot {

    private static volatile ParkingLot instance;

    private final String            name;
    private final List<Floor>       floors;
    private final Map<String, Ticket> activeTickets; // ticketId → Ticket

    private ParkingLot(String name) {
        this.name          = name;
        this.floors        = new ArrayList<>();
        this.activeTickets = new HashMap<>();
    }

    /** Double-checked locking for thread safety. */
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

    /** For testing — allows resetting singleton. */
    public static void resetInstance() { instance = null; }

    public void addFloor(Floor floor) { floors.add(floor); }

    /**
     * Parks vehicle on first available matching spot.
     * Throws ParkingFullException if no spot available.
     */
    public Ticket parkVehicle(Vehicle vehicle) {
        for (Floor floor : floors) {
            ParkingSpot spot = floor.getFreeSpot(vehicle.getType());
            if (spot != null) {
                spot.assignVehicle(vehicle);
                Ticket ticket = new Ticket(vehicle, spot);
                activeTickets.put(ticket.getTicketId(), ticket);
                System.out.println("[PARKED]   " + ticket);
                return ticket;
            }
        }
        throw new ParkingFullException("No free spot for: " + vehicle.getType());
    }

    /**
     * Unparks vehicle using ticketId.
     * Throws InvalidTicketException if ticket not found.
     */
    public void unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) throw new InvalidTicketException(ticketId);

        ticket.setExitTime(LocalDateTime.now());
        ticket.getSpot().removeVehicle();
        activeTickets.remove(ticketId);
        System.out.println("[UNPARKED] Spot freed: " + ticket.getSpot().getSpotId()
                         + " | Vehicle: " + ticket.getVehicle().getRegNo());
    }

    public void displayStatus() {
        System.out.println("\n=== " + name + " Status ===");
        for (Floor floor : floors) {
            System.out.println("  Floor " + floor.getFloorNo() + ":");
            for (ParkingSpot spot : floor.getSpots()) {
                String occupant = spot.isFree()
                        ? "FREE"
                        : "OCCUPIED (" + spot.getParkedVehicle().getRegNo() + ")";
                System.out.println("    " + spot.getSpotId()
                        + " [" + spot.getType() + "] → " + occupant);
            }
        }
        System.out.println();
    }

    public String getName()                      { return name; }
    public List<Floor> getFloors()               { return floors; }
    public Map<String, Ticket> getActiveTickets() { return activeTickets; }
}

