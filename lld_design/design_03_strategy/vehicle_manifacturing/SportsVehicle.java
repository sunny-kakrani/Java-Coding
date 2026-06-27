package lld_design.design_03_strategy.vehicle_manifacturing;

import lld_design.design_03_strategy.vehicle_manifacturing.strategies.DriveStrategy;

public class SportsVehicle extends Vehicle {
    public SportsVehicle(DriveStrategy driveStrategy) {
        super(driveStrategy);
    }

}
