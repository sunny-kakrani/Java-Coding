package lld_design.design_03_strategy.shopping_cart.strategies;

public class PayPalPayment implements PaymentStrategy{

    private String email;

    public PayPalPayment(String email){
        this.email=email;
    }


    @Override
    public void pay(double amoount) {
        System.out.println("Paid "+ amoount +" $ using PayPal account: "+email);

    }
}
