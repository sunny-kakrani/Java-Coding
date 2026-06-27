package lld_design.design_08_parking_lot.models;

import lld_design.design_08_parking_lot.enums.VehicleType;

public class Car extends Vehicle{

    public Car(String number) {
        super(number, VehicleType.CAR);
    }
}
