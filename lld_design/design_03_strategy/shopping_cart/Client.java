package lld_design.design_03_strategy.shopping_cart;

import lld_design.design_03_strategy.shopping_cart.strategies.CreditCardPayment;
import lld_design.design_03_strategy.shopping_cart.strategies.PayPalPayment;
import lld_design.design_03_strategy.shopping_cart.strategies.UpiPayment;

public class Client {

    public static void main(String[] args) {

        ShoppingCart shoppingCart = new ShoppingCart(new CreditCardPayment("XCTYUT6789"));
        shoppingCart.checkoout(100);


        shoppingCart = new ShoppingCart(new PayPalPayment("bunny@gmail.com"));
        shoppingCart.checkoout(500);

        shoppingCart = new ShoppingCart(new UpiPayment("XCVB12345@ybl"));
        shoppingCart.checkoout(6);
    }
}
