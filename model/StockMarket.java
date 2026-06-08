package model;

public class StockMarket {

    public static Stock[] stocks = {

            new Stock("TCS", 3500),
            new Stock("INFY", 1500),
            new Stock("RELIANCE", 2800)
    };

    public static double getPrice(String symbol) {

        for (Stock s : stocks) {

            if (s.getSymbol()
                    .equalsIgnoreCase(symbol))
                return s.getPrice();
        }

        return 0;
    }

    public static void displayPrices() {

        System.out.println("\nLive Prices");

        for (Stock s : stocks) {

            System.out.println(
                    s.getSymbol()
                            + " : ₹"
                            + String.format("%.2f",
                            s.getPrice())
            );
        }
    }
}
