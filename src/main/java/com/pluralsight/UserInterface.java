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
        System.out.printf("                              TOTAL: $%.2f%n", currentOrder.getTotal());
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
        switch (shellChoice) {
            case "1" -> pickedShell = ShellType.CORN;
            case "2" -> pickedShell = ShellType.FLOUR;
            case "3" -> pickedShell = ShellType.HARD_SHELL;
            case "4" -> pickedShell = ShellType.BOWL;
            default -> {
                System.out.println("Invalid shell. Taco not added. ");
                return;
            }
        }
        Taco newTaco = new Taco(pickedTacoSize, pickedShell);
        boolean pickingMeat = true;
        while (pickingMeat) {
            System.out.println("\n1) Carne Asada");
            System.out.println("2) Al Pastor");
            System.out.println("3) Carnitas");
            System.out.println("4) Pollo");
            System.out.println("5) Chorizo");
            System.out.println("6) Pescado");
            System.out.println("0) Done with meat");
            System.out.print("Choose a meat: ");
            String meatChoice = userInput.nextLine().trim();

            MeatType pickedMeat = null;
            switch (meatChoice) {
                case "1" -> pickedMeat = MeatType.CARNE_ASADA;
                case "2" -> pickedMeat = MeatType.AL_PASTOR;
                case "3" -> pickedMeat = MeatType.CARNITAS;
                case "4" -> pickedMeat = MeatType.POLLO;
                case "5" -> pickedMeat = MeatType.CHORIZO;
                case "6" -> pickedMeat = MeatType.PESCADO;
                case "0" -> pickingMeat = false;
                default -> System.out.println("Invalid meat choice.");
            }
            if (pickedMeat != null) {
                boolean wantsExtraMeat = askYesNo("Extra " + pickedMeat + "?");
                newTaco.addMeat(pickedMeat, wantsExtraMeat);
                System.out.println("Added " + pickedMeat);
            }

        }
        boolean pickingCheese = true;
        while (pickingCheese) {
            System.out.println("\n1) Queso Fresco");
            System.out.println("2) Oaxaca");
            System.out.println("3) Cotija");
            System.out.println("4) Cheddar");
            System.out.println("0) Done with cheese");
            System.out.print("Choose a cheese: ");
            String cheeseChoice = userInput.nextLine().trim();

            CheeseType pickedCheese = null;
            switch (cheeseChoice) {
                case "1" -> pickedCheese = CheeseType.QUESO_FRESCO;
                case "2" -> pickedCheese = CheeseType.OAXACA;
                case "3" -> pickedCheese = CheeseType.COTIJA;
                case "4" -> pickedCheese = CheeseType.CHEDDAR;
                case "0" -> pickingCheese = false;
                default -> System.out.println("Invalid cheese choice.");
            }
            if (pickedCheese != null) {
               boolean wantsExtraCheese = askYesNo("Extra " + pickedCheese + "?");
                newTaco.addCheese(pickedCheese, wantsExtraCheese);
                System.out.println("Added " + pickedCheese);
            }
        }

        boolean pickingToppings = true;
        while (pickingToppings) {
            System.out.println("\n1) Lettuce");
            System.out.println("2) Cilantro");
            System.out.println("3) Onions");
            System.out.println("4) Tomatoes");
            System.out.println("5) Jalapenos");
            System.out.println("6) Radish");
            System.out.println("7) Pico de Gallo");
            System.out.println("8) Guacamole");
            System.out.println("9) Corn");
            System.out.println("10) Lime Wedges");
            System.out.println("11) Crema");
            System.out.println("0) Done with toppings");
            System.out.print("Choose toppings(free): ");
            String toppingChoice = userInput.nextLine().trim();

            RegularToppings pickedToppings = null;
            switch (toppingChoice) {
                case "1" -> pickedToppings = RegularToppings.LETTUCE;
                case "2" -> pickedToppings = RegularToppings.CILANTRO;
                case "3" -> pickedToppings = RegularToppings.ONIONS;
                case "4" -> pickedToppings = RegularToppings.TOMATOES;
                case "5" -> pickedToppings = RegularToppings.JALAPENOS;
                case "6" -> pickedToppings = RegularToppings.RADISHES;
                case "7" -> pickedToppings = RegularToppings.PICO_DE_GALLO;
                case "8" -> pickedToppings = RegularToppings.GUACAMOLE;
                case "9" -> pickedToppings = RegularToppings.CORN;
                case "10" -> pickedToppings = RegularToppings.LIME_WEDGES;
                case "11" -> pickedToppings = RegularToppings.CREMA;
                case "0" -> pickingToppings = false;
                default -> System.out.println("Invalid topping choice.");
            }
            if (pickedToppings != null) {
                newTaco.addFreeToppings(pickedToppings);
                System.out.println("Added " + pickedToppings);
            }
        }
        boolean pickingSauce = true;
        while (pickingSauce) {
            System.out.println("\n1) Verde");
            System.out.println("2) Roja");
            System.out.println("3) Chipotle");
            System.out.println("4) Habanero");
            System.out.println("5) Extra Hot");
            System.out.println("0) Done with sauce");
            System.out.print("Choose a sauce: ");
            String sauceChoice = userInput.nextLine().trim();

            SalsaType pickedSauce = null;
            switch (sauceChoice) {
                case "1" -> pickedSauce = SalsaType.VERDE;
                case "2" -> pickedSauce = SalsaType.ROJA;
                case "3" -> pickedSauce = SalsaType.CHIPOTLE;
                case "4" -> pickedSauce = SalsaType.HABANERO;
                case "5" -> pickedSauce = SalsaType.EXTRA_HOT;
                case "0" -> pickingSauce = false;
                default -> System.out.println("Invalid sauce choice.");
            }
            if (pickedSauce != null) {
                newTaco.addSauce(pickedSauce);
                System.out.println("Added " + pickedSauce);
            }
        }

        newTaco.setCoveredInSalsaAndQueso(askYesNo("\nCover in salsa and queso?"));


        currentOrder.addItem(newTaco);
        System.out.println("Add taco - $ " + newTaco.getPrice());
    }

    public boolean askYesNo(String question) {
        System.out.print( question+ " (y/n): ");
        String yesNoAnswer = userInput.nextLine().trim();
        return yesNoAnswer.equalsIgnoreCase("y");
    }


}