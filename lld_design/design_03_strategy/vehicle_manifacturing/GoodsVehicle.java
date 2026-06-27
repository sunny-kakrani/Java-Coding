package lld_design.design_03_strategy.vehicle_manifacturing;

import lld_design.design_03_strategy.vehicle_manifacturing.strategies.DriveStrategy;

public class GoodsVehicle extends Vehicle{

    public GoodsVehicle(DriveStrategy driveStrategy) {
        super(driveStrategy);
    }

    public void m1(){

    }

}
