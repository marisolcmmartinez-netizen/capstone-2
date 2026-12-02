package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    private Scanner userInput = new Scanner(System.in);

    public void homeScreen() {
        boolean running = true;
        while (running) {
            System.out.println("\n === Welcome to Taqueria El Sol ===");
            System.out.println("1) New order");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");
            String choice = userInput.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.println("Starting a new order...");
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
}
