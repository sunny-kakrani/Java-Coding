package lld_design.design_05_decorator;

public class VegDelightPizza implements Pizza{

    @Override
    public String getDescription() {
        return "This is Veg Delight Pizza";
    }

    @Override
    public double getCost() {
        return 400;
    }
}
