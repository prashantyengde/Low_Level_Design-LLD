package lld.parkingslot.model.vehicle;

import lld.parkingslot.enums.VehicleType;
import lld.parkingslot.model.Vehicle;

public class Truck extends Vehicle {
    public Truck(String regNo) {
        super(regNo, VehicleType.TRUCK);
    }
}