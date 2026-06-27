package lld_design.design_08_parking_lot.factory;


import lld_design.design_08_parking_lot.enums.PaymentMode;
import lld_design.design_08_parking_lot.payment.CardPaymentStrategy;
import lld_design.design_08_parking_lot.payment.CashPaymentStrategy;
import lld_design.design_08_parking_lot.payment.PaymentStrategy;
import lld_design.design_08_parking_lot.payment.UPIPaymentStrategy;

public class PaymentStrategyFactory {

    public static PaymentStrategy get (PaymentMode paymentMode){

        return switch(paymentMode){

            case UPI -> new UPIPaymentStrategy();
            case CASH-> new CashPaymentStrategy();
            case CARD -> new CardPaymentStrategy();


        };
    }
}
