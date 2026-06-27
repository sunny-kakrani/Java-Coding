package lld_design.design_07_abstract_factory;

public class Client {

    public static void main(String[] args) {

        VehicleFactory sedanFactory= FactoryProducer.getFactory("sedan");

        Engine sedanEngine=sedanFactory.createEngine();
        Body sedanBody=sedanFactory.buildBody();

        sedanEngine.createEngine();
        sedanBody.buildBody();
    }
}
