package lld.parkingslot;
import lld.parkingslot.model.*;

import java.util.Optional;

import lld.parkingslot.enums.*;
import lld.parkingslot.model.vehicle.*;
import lld.parkingslot.exception.*;
public class ParkingLotDemo {
	 
    public static void main(String[] args) {
 
    	 // Setup parking lot
        ParkingLot lot = ParkingLot.getInstance("Central Parking");
 
        // Floor 1: 2 CAR, 1 BIKE, 1 TRUCK
        Floor floor1 = new Floor(1);
        floor1.addSpot(new ParkingSpot("F1-C1", SpotType.CAR));
        floor1.addSpot(new ParkingSpot("F1-C2", SpotType.CAR));
        floor1.addSpot(new ParkingSpot("F1-B1", SpotType.BIKE));
        floor1.addSpot(new ParkingSpot("F1-T1", SpotType.TRUCK));
 
        // Floor 2: 2 CAR, 1 BIKE
        Floor floor2 = new Floor(2);
        floor2.addSpot(new ParkingSpot("F2-C1", SpotType.CAR));
        floor2.addSpot(new ParkingSpot("F2-C2", SpotType.CAR));
        floor2.addSpot(new ParkingSpot("F2-B1", SpotType.BIKE));
 
        lot.addFloor(floor1);
        lot.addFloor(floor2);
 
        lot.displayStatus();
 
        // Park vehicles
        Vehicle car1  = new Car("MH12AB1234");
        Vehicle car2  = new Car("MH14CD5678");
        Vehicle bike1 = new Bike("MH01EF9999");
        Vehicle truck = new Truck("MH20GH1111");
 
        // --- Approach 1: Optional — safe, no crash ---
        Optional<Ticket> t1 = lot.parkVehicle(car1);
        Optional<Ticket> t2 = lot.parkVehicle(car2);
        Optional<Ticket> t3 = lot.parkVehicle(bike1);
        Optional<Ticket> t4 = lot.parkVehicle(truck);
 
        lot.displayStatus();
 
        // Unpark car1 safely using Optional
        t1.ifPresent(ticket -> lot.unparkVehicle(ticket.getTicketId()));
 
        lot.displayStatus();
 
        // Park another car after freeing spot
        Vehicle car3 = new Car("MH15ZZ0001");
        Optional<Ticket> t5 = lot.parkVehicle(car3);
        t5.ifPresentOrElse(
            ticket -> System.out.println("Car3 parked at: " + ticket.getSpot().getSpotId()),
            ()     -> System.out.println("Car3 could not be parked — lot full")
        );
 
        lot.displayStatus();
 
        // --- Approach 2: parkVehicleOrThrow — fail fast when spot is mandatory ---
        System.out.println("--- Parking full scenario (orThrow) ---");
        try {
            Ticket mustPark = lot.parkVehicleOrThrow(new Truck("MH99XX9999"));
        } catch (ParkingFullException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
 
        // --- Invalid ticket scenario ---
        System.out.println("\n--- Invalid ticket scenario ---");
        try {
            lot.unparkVehicle("fake-ticket-id-123");
        } catch (InvalidTicketException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}