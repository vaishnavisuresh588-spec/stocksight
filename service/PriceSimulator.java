package service;

import model.Stock;
import model.StockMarket;

public class PriceSimulator extends Thread {

    @Override
    public void run() {

        while (true) {

            try {

                for (Stock s :
                        StockMarket.stocks) {

                    double change =
                            (Math.random() * 100)
                                    - 50;

                    double newPrice =
                            s.getPrice()
                                    + change;

                    if (newPrice < 100)
                        newPrice = 100;

                    s.setPrice(newPrice);
                }

                Thread.sleep(5000);

            } catch (Exception e) {

                System.out.println(e);
            }
        }
    }
}
