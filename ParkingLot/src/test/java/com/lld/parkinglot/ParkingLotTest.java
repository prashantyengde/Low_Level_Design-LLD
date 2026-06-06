package com.lld.parkinglot;

import com.lld.parkinglot.enums.SpotType;
import com.lld.parkinglot.exception.InvalidTicketException;
import com.lld.parkinglot.exception.ParkingFullException;
import com.lld.parkinglot.model.*;
import com.lld.parkinglot.service.ParkingLot;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ParkingLotTest {

    private ParkingLot lot;

    @BeforeEach
    void setUp() {
        ParkingLot.resetInstance();
        lot = ParkingLot.getInstance("Test Parking");

        Floor floor = new Floor(1);
        floor.addSpot(new ParkingSpot("F1-C1", SpotType.CAR));
        floor.addSpot(new ParkingSpot("F1-B1", SpotType.BIKE));
        lot.addFloor(floor);
    }

    @Test
    @Order(1)
    void testParkCarSuccessfully() {
        Ticket ticket = lot.parkVehicle(new Car("MH12AB1234"));
        assertNotNull(ticket);
        assertEquals("MH12AB1234", ticket.getVehicle().getRegNo());
    }

    @Test
    @Order(2)
    void testUnparkCarSuccessfully() {
        Ticket ticket = lot.parkVehicle(new Car("MH12AB1234"));
        assertDoesNotThrow(() -> lot.unparkVehicle(ticket.getTicketId()));
        assertTrue(ticket.getSpot().isFree());
    }

    @Test
    @Order(3)
    void testParkingFullThrowsException() {
        lot.parkVehicle(new Car("MH12AB1234"));
        assertThrows(ParkingFullException.class,
                () -> lot.parkVehicle(new Car("MH99ZZ9999")));
    }

    @Test
    @Order(4)
    void testInvalidTicketThrowsException() {
        assertThrows(InvalidTicketException.class,
                () -> lot.unparkVehicle("invalid-ticket-id"));
    }

    @Test
    @Order(5)
    void testBikeParksInBikeSpotOnly() {
        Ticket ticket = lot.parkVehicle(new Bike("MH01EF9999"));
        assertEquals(SpotType.BIKE, ticket.getSpot().getType());
    }

    @Test
    @Order(6)
    void testSpotFreedAfterUnpark() {
        Ticket ticket = lot.parkVehicle(new Car("MH12AB1234"));
        lot.unparkVehicle(ticket.getTicketId());
        // Should be able to park again after freeing
        Ticket ticket2 = lot.parkVehicle(new Car("MH99ZZ9999"));
        assertNotNull(ticket2);
    }
}
