package lld_design.design_07_abstract_factory;

public interface VehicleFactory {

    Engine createEngine();
    Body buildBody();
}
