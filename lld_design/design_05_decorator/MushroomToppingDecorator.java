package lld_design.design_05_decorator;

public class MushroomToppingDecorator extends ToppingDecorator{

    public MushroomToppingDecorator(Pizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription()+"With Extra Mushrooms !!!!!!!";
    }

    @Override
    public double getCost() {
        return basePizza.getCost()+60;
    }
}
