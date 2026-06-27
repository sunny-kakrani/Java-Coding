package lld_design.design_04_observer;

import lld_design.design_04_observer.observable.IphoneStockObservable;
import lld_design.design_04_observer.observable.StockObservable;
import lld_design.design_04_observer.observable.TVStockObservable;
import lld_design.design_04_observer.observer.EmailNotificationObserver;
import lld_design.design_04_observer.observer.Observer;
import lld_design.design_04_observer.observer.SMSNotificationObserver;

public class Client {

    public static void main(String[] args) {

        StockObservable iphoneStockObservable = new IphoneStockObservable();

        iphoneStockObservable.addObserver(new SMSNotificationObserver("Sunny","9981142653",new IphoneStockObservable()) );
        iphoneStockObservable.addObserver(new SMSNotificationObserver("Jyoti","8223928607", new IphoneStockObservable()));
        iphoneStockObservable.addObserver(new EmailNotificationObserver("Harsha","Harsha.Kakrani@gmail.com", new IphoneStockObservable()));

        iphoneStockObservable.addStockCount(20);

        StockObservable tvStockObservable = new TVStockObservable();

        tvStockObservable.addObserver(new SMSNotificationObserver("Rohan","8319967229", new TVStockObservable()));


        tvStockObservable.addStockCount(100);


    }
}
