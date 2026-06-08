package service;

import exception.InvalidTradeException;

public interface TradingOperations {

    void buyStock(String symbol, int qty)
            throws InvalidTradeException;

    void sellStock(String symbol, int qty)
            throws InvalidTradeException;
}
