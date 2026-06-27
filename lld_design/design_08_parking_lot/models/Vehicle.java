package lld_design.design_08_parking_lot.models;

import lld_design.design_08_parking_lot.enums.VehicleType;



public abstract class Vehicle {

    private   String number;
    private  VehicleType vehicleType;

    public Vehicle(String number , VehicleType vehicleType){
        this.number= number;
        this.vehicleType= vehicleType;
    }

}
