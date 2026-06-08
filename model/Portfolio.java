package model;

import service.TradingOperations;
import exception.InvalidTradeException;

public class Portfolio extends Stock
        implements TradingOperations {

    private String[] ownedStocks = new String[20];
    private int[] quantities = new int[20];

    private Trade[] history = new Trade[100];
    private int tradeCount = 0;

    public Portfolio() {
        super("Portfolio", 0);
    }

    @Override
    public void buyStock(String symbol, int qty)
            throws InvalidTradeException {

        if (qty <= 0)
            throw new InvalidTradeException(
                    "Quantity must be positive");

        int index = findStock(symbol);

        if (index == -1) {
            index = addStock(symbol);
        }

        quantities[index] += qty;

        history[tradeCount++] =
                new Trade("BUY",
                        symbol,
                        qty,
                        StockMarket.getPrice(symbol));

        System.out.println("Stock Purchased.");
    }

    @Override
    public void sellStock(String symbol, int qty)
            throws InvalidTradeException {

        int index = findStock(symbol);

        if (index == -1)
            throw new InvalidTradeException(
                    "Stock not found");

        if (quantities[index] < qty)
            throw new InvalidTradeException(
                    "Insufficient quantity");

        quantities[index] -= qty;

        history[tradeCount++] =
                new Trade("SELL",
                        symbol,
                        qty,
                        StockMarket.getPrice(symbol));

        System.out.println("Stock Sold.");
    }

    private int addStock(String symbol) {

        for (int i = 0; i < ownedStocks.length; i++) {

            if (ownedStocks[i] == null) {
                ownedStocks[i] = symbol;
                return i;
            }
        }
        return -1;
    }

    private int findStock(String symbol) {

        for (int i = 0; i < ownedStocks.length; i++) {

            if (symbol.equalsIgnoreCase(
                    ownedStocks[i]))
                return i;
        }

        return -1;
    }

    public void displayPortfolio() {

        System.out.println("\nPortfolio");

        for (int i = 0; i < ownedStocks.length; i++) {

            if (ownedStocks[i] != null) {

                System.out.println(
                        ownedStocks[i]
                                + " Qty: "
                                + quantities[i]
                );
            }
        }
    }

    public void displayHistory() {

        System.out.println("\nTrade History");

        for (int i = 0; i < tradeCount; i++) {
            System.out.println(history[i]);
        }
    }
}
