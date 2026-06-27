package lld_design.design_06_factory.simple_factory;

public class VehicleFactory {

    public static Vehicle getVehicle(VehicleType vehicleType){

        if(VehicleType.BIKE==vehicleType)
            return new Bike();

        else if(VehicleType.CAR==vehicleType)
            return new Car();

        else if(VehicleType.BUS==vehicleType)
            return new Bus();

        return null;
    }

}
