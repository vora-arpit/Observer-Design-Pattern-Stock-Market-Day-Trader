package com.observer.observer;

import java.util.ArrayList;
import java.util.List;

public class Stock {

    private final String symbol;
    private double price;
    private final List<Observer> observers = new ArrayList<>();

    public Stock(String symbol, double initialPrice) {
        this.symbol = symbol;
        this.price = initialPrice;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void changePrice(double newPrice) {
        this.price = newPrice;
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(symbol, price);
        }
    }
}
