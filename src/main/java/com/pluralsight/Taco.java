package com.pluralsight;

import java.util.ArrayList;

public class Taco {
    private TacoSize tacoSize;
    private ShellType shellChoice;

    private MeatType chosenMeat;
    private boolean wantsExtraMeat;

    private CheeseType chosenCheese;
    private boolean wantsExtraCheese;

    private ArrayList<RegularToppings> freeToppings;
    private ArrayList<SalsaType> chosenSauces;
    private boolean coveredInSalsaAndQueso;

    public Taco(TacoSize tacoSize, ShellType shellChoice) {
        this.tacoSize = tacoSize;
        this.shellChoice = shellChoice;
        freeToppings = new ArrayList<>();
        chosenSauces = new ArrayList<>();
    }

}
