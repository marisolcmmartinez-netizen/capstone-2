package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    private Scanner userInput = new Scanner(System.in);

    public void homeScreen() {
        boolean running = true; // keeps the menu looping until they choose exit
        while (running) {
            System.out.println("\n=== Welcome to Taqueria El Sol ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");
            String choice = userInput.nextLine().trim(); // read their choice and trim removes extra space

            switch (choice) {
                case "1" -> {
                    orderScreen();
                }
                case "0" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> {
                    System.out.println("Invalid choice, try again.");
                }


            }
        }
    }

    public void orderScreen() {
        Order currentOrder = new Order();
        boolean ordering = true;
        while (ordering) {
            System.out.println("\n=== Your Order ===");
            System.out.println("1) Add Taco");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips & Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Choose an option: ");
            String orderChoice = userInput.nextLine().trim();

            switch (orderChoice) {
                case "1" -> {
                    System.out.println("Add taco coming soon...");
                }
                case "2" -> {
                    addDrinkScreen(currentOrder);
                }
                case "3" -> {
                    System.out.println("Add chips coming soon...");
                }
                case "4" -> {
                    System.out.println("Checkout coming soon...");
                }
                case "0" -> {
                    System.out.println("Order canceled.");
                    ordering = false;
                }
                default -> {
                    System.out.println("Invalid choice, try again.");
                }
            }
        }
    }

    public void addDrinkScreen(Order currentOrder) {
        System.out.println("\n=== Add Drink ===");
        System.out.println("1) Small ($2.00)");
        System.out.println("2) Medium ($2.50)");
        System.out.println("3) Large  ($3.00)");
        System.out.print("Choose a size: ");
        String sizeChoice = userInput.nextLine().trim();

        Size drinkSize;
        switch (sizeChoice) {
            case "1" -> drinkSize = Size.SMALL;
            case "2" -> drinkSize = Size.MEDIUM;
            case "3" -> drinkSize = Size.LARGE;
            default -> {
                System.out.println("Invalid size. Drink not added. ");
                return;
            }
        }
        System.out.print("What flavor? ");
        String drinkFlavor = userInput.nextLine().trim();

        Drink newDrink = new Drink(drinkSize, drinkFlavor);
        currentOrder.addItem(newDrink);
        System.out.println("Added: " + newDrink.getDescription() + " - $" + newDrink.getPrice());
    }
}
