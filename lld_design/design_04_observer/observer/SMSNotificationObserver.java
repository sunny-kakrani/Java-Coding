package lld_design.design_04_observer.observer;

import lld_design.design_04_observer.observable.StockObservable;

public class SMSNotificationObserver implements Observer {

    private String name;
    private String phoneNumber;
    private StockObservable stockObservable;

    public SMSNotificationObserver(String name,String phoneNumber,StockObservable stockObservable){
        this.name=name;
        this.phoneNumber= phoneNumber;
        this.stockObservable=stockObservable;
    }

    @Override
    public void update() {
        System.out.println(name+" is notified about "+stockObservable.productInfo() +"on this phone number "+phoneNumber);
    }
}
