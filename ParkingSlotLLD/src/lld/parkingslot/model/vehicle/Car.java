package lld.parkingslot.model.vehicle;

import lld.parkingslot.enums.VehicleType;
import lld.parkingslot.model.Vehicle;

public class Car extends Vehicle {
    public Car(String regNo) {
        super(regNo, VehicleType.CAR);
    }
}