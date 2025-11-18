package com.observer.observer;

public class StockObserver implements Observer {

    public double lastPrice = -1;

    @Override
    public void update(String symbol, double price) {
        String direction = "";

        if (lastPrice == -1) {
            direction = "(initial price)";
        } else if (price > lastPrice) {
            direction = "↑ Price went UP";
        } else if (price < lastPrice) {
            direction = "↓ Price went DOWN";
        } else {
            direction = "(no change)";
        }

        System.out.printf("Stock Update → %s : $%.2f %s%n", symbol, price, direction);
        lastPrice = price;
    }
}
