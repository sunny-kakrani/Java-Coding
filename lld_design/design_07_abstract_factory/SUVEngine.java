package lld_design.design_07_abstract_factory;

public class SUVEngine implements Engine{

    @Override
    public void createEngine() {
        System.out.println("SUV Engine Implementation");
    }
}
