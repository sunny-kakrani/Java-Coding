package lld_design.design_08_parking_lot.factory;


import lld_design.design_08_parking_lot.enums.VehicleType;

import lld_design.design_08_parking_lot.models.Bike;
import lld_design.design_08_parking_lot.models.Car;
import lld_design.design_08_parking_lot.models.Truck;
import lld_design.design_08_parking_lot.models.Vehicle;

import static lld_design.design_08_parking_lot.enums.VehicleType.*;

public class VehicleFactory {

    public static Vehicle getVehicle(String number , VehicleType vehicleType){

       return switch(vehicleType){

           case CAR -> new Car(number);
           case BIKE -> new Bike(number);
           case TRUCK -> new Truck(number);
       };
    }

}
