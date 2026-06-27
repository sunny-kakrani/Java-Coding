package lld_design.design_03_strategy.vehicle_manifacturing;

import lld_design.design_03_strategy.vehicle_manifacturing.strategies.DriveStrategy;

public class PassengerVehicle extends Vehicle{

    public PassengerVehicle(DriveStrategy driveStrategy){
        super(driveStrategy);
    }


}
