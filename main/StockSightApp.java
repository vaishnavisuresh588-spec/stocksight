package main;

import java.util.Scanner;

import model.Portfolio;
import model.StockMarket;

import service.PriceSimulator;
import service.AlertSystem;

import exception.InvalidTradeException;

public class StockSightApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Portfolio portfolio =
                new Portfolio();

        PriceSimulator simulator =
                new PriceSimulator();

        simulator.start();

        int choice;

        do {

            System.out.println("\n===== STOCKSIGHT =====");

            System.out.println("1. View Prices");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. Portfolio");
            System.out.println("5. Trade History");
            System.out.println("6. Set Alert");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:

                        StockMarket.displayPrices();
                        break;

                    case 2:

                        System.out.print("Stock Name: ");
                        String buyStock = sc.next();

                        System.out.print("Quantity: ");
                        int buyQty = sc.nextInt();

                        portfolio.buyStock(
                                buyStock,
                                buyQty);

                        break;

                    case 3:

                        System.out.print("Stock Name: ");
                        String sellStock = sc.next();

                        System.out.print("Quantity: ");
                        int sellQty = sc.nextInt();

                        portfolio.sellStock(
                                sellStock,
                                sellQty);

                        break;

                    case 4:

                        portfolio.displayPortfolio();
                        break;

                    case 5:

                        portfolio.displayHistory();
                        break;

                    case 6:

                        System.out.print("Stock: ");
                        String stock =
                                sc.next();

                        System.out.print(
                                "Target Price: ");

                        double price =
                                sc.nextDouble();

                        AlertSystem alert =
                                new AlertSystem(
                                        stock,
                                        price);

                        alert.start();

                        break;

                    case 7:

                        System.out.println(
                                "Thank You");

                        break;

                    default:

                        System.out.println(
                                "Invalid Choice");
                }

            }
            catch (InvalidTradeException e) {

                System.out.println(
                        "Trade Error : "
                                + e.getMessage());
            }
            catch (Exception e) {

                System.out.println(
                        "Invalid Input");
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}
