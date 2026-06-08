package service;

import model.StockMarket;

public class AlertSystem extends Thread {

    private String stock;
    private double targetPrice;

    public AlertSystem(
            String stock,
            double targetPrice) {

        this.stock = stock;
        this.targetPrice = targetPrice;
    }

    @Override
    public void run() {

        while (true) {

            double current =
                    StockMarket.getPrice(stock);

            if (current >= targetPrice) {

                System.out.println(
                        "\nALERT : "
                                + stock
                                + " crossed ₹"
                                + targetPrice
                );

                break;
            }

            try {
                Thread.sleep(3000);
            }
            catch (Exception e) {
            }
        }
    }
}
