package lld_design.design_07_abstract_factory;

public class SedanFactory implements VehicleFactory{


    @Override
    public Engine createEngine() {
        return new SedanEngine();
    }

    @Override
    public Body buildBody() {
        return new SedanBody();
    }
}
