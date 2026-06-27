package lld_design.design_03_strategy.shopping_cart.strategies;

public class CreditCardPayment implements PaymentStrategy{

    private String cardNumber;

    public  CreditCardPayment(String cardNumber){
        this.cardNumber= cardNumber;
    }

    @Override
    public void pay(double amoount) {
        System.out.println("Paid "+ amoount +" $ using credit card number : "+cardNumber);
    }
}
