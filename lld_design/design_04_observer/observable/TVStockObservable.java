package lld_design.design_04_observer.observable;

import lld_design.design_04_observer.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class TVStockObservable implements StockObservable{

    List<Observer> TVObserverList = new ArrayList<>();
    int stockCount=0;

    @Override
    public void addObserver(Observer obj) {
        TVObserverList.add(obj);
    }

    @Override
    public void removeObserver(Observer obj) {
        TVObserverList.remove(obj);
    }

    @Override
    public void notifyObservers() {

        for(Observer observer:TVObserverList){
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
        return "TV stock";
    }
}
