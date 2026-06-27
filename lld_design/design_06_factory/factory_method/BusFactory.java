package lld_design.design_06_factory.factory_method;

public class BusFactory implements VehicleFactory{

    @Override
    public Vehicle createVehicle() {
        return new Bus();
    }
}
