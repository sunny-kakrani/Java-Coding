package lld_design.design_08_parking_lot.models;

import lld_design.design_08_parking_lot.enums.VehicleType;

public class Bike extends Vehicle {
    public Bike(String number) {
        super(number, VehicleType.BIKE);
    }
}
