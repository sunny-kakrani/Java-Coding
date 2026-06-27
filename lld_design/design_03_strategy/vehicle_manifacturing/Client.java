package lld_design.design_03_strategy.vehicle_manifacturing;

import lld_design.design_03_strategy.vehicle_manifacturing.strategies.NormalDriveStrategy;
import lld_design.design_03_strategy.vehicle_manifacturing.strategies.SportsDriveStrategy;

public class Client {

    public static void main(String[] args) {

        System.out.println("###### Strategy Design Pattern ######");
        System.out.println("###### Example: Vehicle Drive Modes######");

        Vehicle vehicle = new SportsVehicle(new SportsDriveStrategy());
        vehicle.drive();




        vehicle= new GoodsVehicle(new NormalDriveStrategy()) ;
        vehicle.drive();

        vehicle = new PassengerVehicle(new NormalDriveStrategy());
        vehicle.drive();

    }
}
