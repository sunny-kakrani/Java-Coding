package lld_design.parking_lot;

public abstract class Vehicle {

     String vehicleNumber;
     VehicleType vehicleType;

    public Vehicle(String vehicleNumber, VehicleType vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }
}
