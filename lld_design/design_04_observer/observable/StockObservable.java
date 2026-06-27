package lld_design.design_04_observer.observable;

import lld_design.design_04_observer.observer.Observer;

public interface StockObservable {

    void addObserver(Observer obj);

    void removeObserver(Observer obj);

    void notifyObservers();

    void addStockCount(int newStockAdded);

    String productInfo();
}
