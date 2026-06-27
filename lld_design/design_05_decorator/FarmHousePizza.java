package lld_design.design_05_decorator;

public class FarmHousePizza implements Pizza {

    @Override
    public String getDescription() {
        return "This is FarmHouse Pizza ";
    }

    @Override
    public double getCost() {
        return 300;
    }
}
