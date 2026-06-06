package lld.parkingslot.model.vehicle;

import lld.parkingslot.model.Vehicle;
import lld.parkingslot.enums.*;

public class Bike extends Vehicle {
	 public Bike(String regNo) {
	        super(regNo, VehicleType.BIKE);
	    }
}
