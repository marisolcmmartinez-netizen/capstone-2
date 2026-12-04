package com.pluralsight;

import java.util.ArrayList;

public class Taco implements OrderItem {
    private TacoSize tacoSize;
    private ShellType shellChoice;

    private ArrayList<MeatType> chosenMeat;
    private ArrayList<MeatType> extraMeat;

    private ArrayList<CheeseType> chosenCheese;
    private ArrayList<CheeseType> extraCheese;


    private ArrayList<RegularToppings> freeToppings;
    private ArrayList<SalsaType> chosenSauce;
    private boolean coveredInSalsaAndQueso;

    public Taco(TacoSize tacoSize, ShellType shellChoice) {
        this.tacoSize = tacoSize;
        this.shellChoice = shellChoice;
        freeToppings = new ArrayList<>();
        chosenSauce = new ArrayList<>();
        chosenMeat = new ArrayList<>();
        extraMeat = new ArrayList<>();
        chosenCheese = new ArrayList<>();
        extraCheese = new ArrayList<>();
    }

    public void addMeat(MeatType meatPicked, boolean wantsExtra) {
        if (!chosenMeat.contains(meatPicked)) {
            chosenMeat.add(meatPicked);
        }
        if (wantsExtra && !extraMeat.contains(meatPicked)) {
            extraMeat.add(meatPicked);
        }
    }

    public void addCheese(CheeseType cheesePicked, boolean wantsExtra) {
        if (!chosenCheese.contains(cheesePicked)) {
            chosenCheese.add(cheesePicked);
        }
        if (wantsExtra && !extraCheese.contains(cheesePicked)) {
            extraCheese.add(cheesePicked);
        }
    }

    public void addFreeToppings(RegularToppings toppingsPicked) {
        if (!freeToppings.contains(toppingsPicked)) {
            freeToppings.add(toppingsPicked);
        }
    }

    public void addSauce(SalsaType saucePicked) {
        if (!chosenSauce.contains(saucePicked)) {
            chosenSauce.add(saucePicked);
        }
    }

    public void setCoveredInSalsaAndQueso(boolean covered) {
        coveredInSalsaAndQueso = covered;
    }

    private double getShellPrice() {
        if (tacoSize == TacoSize.SINGLE) {
            return 3.50;
        } else if (tacoSize == TacoSize.THREE_TACO_PLATE) {
            return 5.00;
        } else if (tacoSize == TacoSize.BURRITO) {
            return 8.50;
        }
        return 0;
    }

    private double getMeatPrice() {
        double pricePerMeat = 0;
        double pricePerExtra = 0;
        if (tacoSize == TacoSize.SINGLE) {
            pricePerMeat = 1.00;
            pricePerExtra = 0.50;
        } else if (tacoSize == TacoSize.THREE_TACO_PLATE) {
            pricePerMeat = 2.00;
            pricePerExtra = 1.00;
        } else if (tacoSize == TacoSize.BURRITO) {
            pricePerMeat = 3.00;
            pricePerExtra = 1.50;
        }
        return (chosenMeat.size() * pricePerMeat) + (extraMeat.size() * pricePerExtra);
    }

    private double getCheesePrice() {
        double pricePerCheese = 0;
        double pricePerExtra = 0;
        if (tacoSize == TacoSize.SINGLE) {
            pricePerCheese = 0.75;
            pricePerExtra = 0.30;
        } else if (tacoSize == TacoSize.THREE_TACO_PLATE) {
            pricePerCheese = 1.50;
            pricePerExtra = 0.60;
        } else if (tacoSize == TacoSize.BURRITO) {
            pricePerCheese = 2.25;
            pricePerExtra = 0.90;
        }
        return (chosenCheese.size() * pricePerCheese) + (extraCheese.size() * pricePerExtra);
    }

    public double getPrice() {
        return getShellPrice() + getMeatPrice() + getCheesePrice();
    }

    public String getDescription() {
        String details = tacoSize + " - " + shellChoice;

        if (chosenMeat.size() > 0) {
            details += "\n Meats: " + chosenMeat;
        }
        if (extraMeat.size() > 0) {
            details += "\n Extra meat: " + extraMeat;
        }
        if (chosenCheese.size() > 0) {
            details += "\n Cheese: " + chosenCheese;
        }
        if (extraCheese.size() > 0) {
            details += "\n Extra Cheese: " + extraCheese;
        }
        if (freeToppings.size() > 0) {
            details += "\n Toppings: " + freeToppings;
        }
        if (chosenSauce.size() > 0) {
            details += "\n Sauce: " + chosenSauce;
        }
        if (coveredInSalsaAndQueso) {
            details += "\n Covered in salsa and queso";
        }
        details += "\n Taco total";
        return details;
    }
}
