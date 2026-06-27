package lld_design.design_08_parking_lot.models;

import lld_design.design_08_parking_lot.enums.VehicleType;

public class Truck extends Vehicle{
    public Truck(String number) {
        super(number, VehicleType.TRUCK);
    }
}
