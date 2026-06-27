package lld_design.design_07_abstract_factory;

public class FactoryProducer {

    public static VehicleFactory getFactory(String carType){

        if(carType.equals("sedan"))
            return new SedanFactory();

        else if (carType.equals("suv"))
            return new SUVFactory();

        return null;
    }
}
