package com.observer;

import com.observer.observer.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StockTest {

    @Test
    void testObserverReceivesUpdates() {
        Stock s = new Stock("AAPL", 150);
        StockObserver ob = new StockObserver();

        s.addObserver(ob);
        s.changePrice(155);

        assertEquals(155, ob.lastPrice);
    }

    @Test
    void testMultipleUpdates() {
        Stock s = new Stock("AAPL", 150);
        StockObserver ob = new StockObserver();

        s.addObserver(ob);
        s.changePrice(152);
        s.changePrice(148);

        assertEquals(148, ob.lastPrice);
    }
}
