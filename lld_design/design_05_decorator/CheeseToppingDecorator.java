package lld_design.design_05_decorator;

public class CheeseToppingDecorator extends ToppingDecorator{

    public CheeseToppingDecorator(Pizza basePizza) {
       super(basePizza);
    }

    @Override
    public String getDescription() {
        return  basePizza.getDescription()+ "With Extra Cheese !!!!!!!";
    }

    @Override
    public double getCost() {
        return basePizza.getCost()+40;
    }
}
