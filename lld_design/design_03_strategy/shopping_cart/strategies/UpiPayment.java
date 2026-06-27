package lld_design.design_03_strategy.shopping_cart.strategies;

public class UpiPayment implements PaymentStrategy {

    private String upiId;

    public UpiPayment(String upiId){
        this.upiId= upiId;
    }

    @Override
    public void pay(double amoount) {
        System.out.println("Paid "+ amoount +" $ using Upi id: "+upiId);

    }
}
