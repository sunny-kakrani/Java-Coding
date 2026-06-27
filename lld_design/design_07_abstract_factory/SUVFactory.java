package lld_design.design_07_abstract_factory;

public class SUVFactory implements VehicleFactory{

    @Override
    public Engine createEngine() {
        return new SUVEngine();
    }

    @Override
    public Body buildBody() {
        return  new SUVBody();
    }
}
