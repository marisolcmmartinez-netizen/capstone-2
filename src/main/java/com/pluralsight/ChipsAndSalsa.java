package com.pluralsight;

public class ChipsAndSalsa implements OrderItem {

    private SalsaType chosenSalsa;

    public ChipsAndSalsa(SalsaType chosenSalsa) {
        this.chosenSalsa = chosenSalsa;
    }

    public SalsaType getChosenSalsa() {
        return chosenSalsa;
    }

    public double getPrice() {
        return 1.50;
    }

    public String getDescription() {
        return "Chips & Salsa - " + chosenSalsa;
    }
}
