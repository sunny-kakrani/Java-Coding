package lld_design.design_06_factory.factory_method;

public class Client {

    public static void main(String[] args) {

        VehicleFactory vehicleFactory = new BikeFactory();

        Vehicle bike=vehicleFactory.createVehicle();

        bike.drive();
    }
}
