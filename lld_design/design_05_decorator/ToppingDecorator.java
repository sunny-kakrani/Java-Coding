package lld_design.design_05_decorator;

public abstract class ToppingDecorator implements Pizza {

    Pizza basePizza;

    public ToppingDecorator(Pizza basePizza){
        this.basePizza= basePizza;
    }
}
