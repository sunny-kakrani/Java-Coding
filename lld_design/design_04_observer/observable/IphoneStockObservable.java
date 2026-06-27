package lld_design.design_04_observer.observable;

import lld_design.design_04_observer.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class IphoneStockObservable implements StockObservable{

    List<Observer> iphoneObserverList = new ArrayList<>();
    int stockCount=0;

    @Override
    public void addObserver(Observer obj) {
        iphoneObserverList.add(obj);
    }

    @Override
    public void removeObserver(Observer obj) {
        iphoneObserverList.remove(obj);
    }

    @Override
    public void notifyObservers() {

        for(Observer observer:iphoneObserverList){
            observer.update();
        }
    }

    @Override
    public void addStockCount(int newStockAdded) {

        if(stockCount==0){
            stockCount+=newStockAdded;
            notifyObservers();

        }
        else{
            stockCount+=newStockAdded;
        }

    }

    @Override
    public String productInfo() {
        return "Iphone stock ";
    }

}
