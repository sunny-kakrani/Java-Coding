package lld_design.design_03_strategy.vehicle_manifacturing.strategies;

public class SportsDriveStrategy implements DriveStrategy {

    @Override
    public void drive() {
        System.out.println("Driving Capability: Sports");
    }
}
