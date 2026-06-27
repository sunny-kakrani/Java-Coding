package lld_design.design_06_factory.simple_factory;

public class Client {

    public static void main(String[] args) {

        Vehicle busObject= VehicleFactory.getVehicle(VehicleType.BUS);
        busObject.drive();


        Vehicle bikeObj = VehicleFactory.getVehicle(VehicleType.BIKE);
        bikeObj.drive();
        

        Vehicle carObj =  VehicleFactory.getVehicle(VehicleType.CAR);
        carObj.drive();
    }
}
