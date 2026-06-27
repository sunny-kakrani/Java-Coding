package lld_design.design_05_decorator;

public class MargheritaPizza implements Pizza{

    @Override
    public String getDescription() {
        return "This is Margherita Pizza";
    }

    @Override
    public double getCost() {
        return 200;
    }
}
