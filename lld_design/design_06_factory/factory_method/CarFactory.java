package lld_design.design_06_factory.factory_method;

public class CarFactory implements VehicleFactory{

    @Override
    public Vehicle createVehicle() {
        return new Car();
    }
}
