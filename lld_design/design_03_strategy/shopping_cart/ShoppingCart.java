package lld_design.design_03_strategy.shopping_cart;

import lld_design.design_03_strategy.shopping_cart.strategies.PaymentStrategy;

public class ShoppingCart {

    private PaymentStrategy paymentStrategy;

    public ShoppingCart(PaymentStrategy paymentStrategy){
        this.paymentStrategy=paymentStrategy;
    }

    public void checkoout(double amount){
        paymentStrategy.pay(amount);
    }
}
