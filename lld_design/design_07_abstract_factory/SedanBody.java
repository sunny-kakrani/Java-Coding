package lld_design.design_07_abstract_factory;

public class SedanBody implements Body{

    @Override
    public void buildBody() {
        System.out.println("Sedan Body is created");
    }
}
