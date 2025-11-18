package com.observer;

import com.observer.observer.Stock;
import com.observer.observer.StockObserver;

import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class StockDemo {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
//        System.out.printf("Hello and welcome!");

//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);
//        }

        System.out.println("=== Observer Pattern Demo — Stock Market ===");

        Stock apple = new Stock("AAPL", 150.00);
        StockObserver trader1 = new StockObserver();
        StockObserver trader2 = new StockObserver();

        apple.addObserver(trader1);
        apple.addObserver(trader2);

        Random rand = new Random();

        for (int i = 0; i < 6; i++) {
            double newPrice = 140 + rand.nextDouble() * 20;
            apple.changePrice(newPrice);

            try { Thread.sleep(400); } catch (Exception ignored) {}
        }
    }
}