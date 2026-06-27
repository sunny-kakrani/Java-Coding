package lld_design.design_04_observer.observer;

import lld_design.design_04_observer.observable.StockObservable;

public class EmailNotificationObserver implements Observer {

    private String name;
    private String email;
    private StockObservable stockObservable;


    public EmailNotificationObserver(String name,String email,StockObservable stockObservable){
        this.name=name;
        this.email= email;
        this.stockObservable=stockObservable;
    }
    @Override
    public void update() {
        System.out.println(name+" is notified about "+stockObservable.productInfo() +"on this "+email);

    }
}
