package lld_design.design_03_strategy.vehicle_manifacturing;

import lld_design.design_03_strategy.vehicle_manifacturing.strategies.DriveStrategy;

public abstract class Vehicle {

    private DriveStrategy driveStrategy;

    public Vehicle(DriveStrategy driveStrategy){
        this.driveStrategy=driveStrategy;
    }

    public void drive(){
        driveStrategy.drive();
    }

}
