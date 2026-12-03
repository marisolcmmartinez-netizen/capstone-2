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
                   addTacoScreen(currentOrder);
                }
                case "2" -> {
                    addDrinkScreen(currentOrder);
                }
                case "3" -> {
                    addChipsScreen(currentOrder);
                }
                case "4" -> {
                    boolean confirmed = checkOutScreen(currentOrder);
                    if (confirmed) {
                        ordering = false;
                    }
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

    public void addChipsScreen(Order currentOrder) {
        System.out.println("\n=== Add Chips & Salsa ($1.50) === ");
        System.out.println("1) Verde");
        System.out.println("2) Roja");
        System.out.println("3) Chipotle");
        System.out.println("4) Habanero");
        System.out.println("5) Extra Hot");
        System.out.print("Choose a salsa: ");
        String salsaChoice = userInput.nextLine().trim();

        SalsaType pickedSalsa;
        switch (salsaChoice) {
            case "1" -> pickedSalsa = SalsaType.VERDE;
            case "2" -> pickedSalsa = SalsaType.ROJA;
            case "3" -> pickedSalsa = SalsaType.CHIPOTLE;
            case "4" -> pickedSalsa = SalsaType.HABANERO;
            case "5" -> pickedSalsa = SalsaType.EXTRA_HOT;
            default -> {
                System.out.println("Invalid salsa. Chips not added. ");
                return;
            }
        }
        ChipsAndSalsa newChips = new ChipsAndSalsa(pickedSalsa);
        currentOrder.addItem(newChips);
        System.out.println("Added: " + newChips.getDescription() + " - $" + newChips.getPrice());
    }

    public boolean checkOutScreen(Order currentOrder) {
        if (currentOrder.getItemsOnOrder().size() == 0) {
            System.out.println("Your order is empty. Add something first.");
            return false;
        }
        System.out.println("\n=== Checkout ===");
        for (OrderItem currentItem : currentOrder.getItemsOnOrder()) {
            System.out.printf("+ %s - $%.2f%n", currentItem.getDescription(), currentItem.getPrice());
        }
        System.out.println("-------------------------------------------------------------------------------------");
        System.out.printf("                       TOTAL: $%.2f%n", currentOrder.getTotal());
        System.out.println("-------------------------------------------------------------------------------------");

        System.out.println("\n1) Confirm");
        System.out.println("0) Go Back");
        System.out.print("Choose option: ");
        String checkoutChoice = userInput.nextLine().trim();

        if (checkoutChoice.equals("1")) {
            System.out.println("Order complete!");
            return true;
        }
        return false;
    }

    public void addTacoScreen(Order currentOrder) {
        System.out.println("\n====== Add Taco =====");
        System.out.println("1) Single Taco ($3.50)");
        System.out.println("2) 3 Taco Plate ($5.00)");
        System.out.println("3) Burrito ($8.50)");
        System.out.print("Choose a size: ");
        String tacoSizeChoice = userInput.nextLine().trim();

        TacoSize pickedTacoSize;
        switch (tacoSizeChoice) {
            case "1" -> pickedTacoSize = TacoSize.SINGLE;
            case "2" -> pickedTacoSize = TacoSize.THREE_TACO_PLATE;
            case "3" -> pickedTacoSize = TacoSize.BURRITO;
            default -> {
                System.out.println("Invalid size. Taco not added. ");
                return;
            }
        }
        System.out.println("\n1) Corn");
        System.out.println("2) Flour");
        System.out.println("3) Hard Shell");
        System.out.println("4) Bowl");
        System.out.print("Choose a shell: ");
        String shellChoice = userInput.nextLine().trim();

        ShellType pickedShell;
        switch (tacoSizeChoice) {
            case "1" -> pickedShell = ShellType.HARD_SHELL;
            case "2" -> pickedShell = ShellType.FLOUR;
            case "3" -> pickedShell = ShellType.HARD_SHELL;
            case "4" -> pickedShell = ShellType.BOWL;
            default -> {
                System.out.println("Invalid shell. Taco not added. ");
                return;
            }
        }
        Taco newTaco = new Taco(pickedTacoSize, pickedShell);

        currentOrder.addItem(newTaco);
        System.out.println("Add taco - $ " + newTaco.getPrice());
    }
}