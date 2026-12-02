package com.pluralsight;

import java.util.ArrayList;

public class Taco implements OrderItem {
    private TacoSize tacoSize;
    private ShellType shellChoice;

    private ArrayList<MeatType> chosenMeat;
    private ArrayList<MeatType> extraMeat;

    private CheeseType chosenCheese;
    private boolean wantsExtraCheese;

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
    }

    public void addMeat(MeatType meatPicked, boolean wantsExtra) {
        if (!chosenMeat.contains(meatPicked)) {
            chosenMeat.add(meatPicked);
        }
        if (wantsExtra && !extraMeat.contains(meatPicked)) {
            extraMeat.add(meatPicked);
        }
    }

    public void setCheese(CheeseType cheesePicked, boolean extra) {
        chosenCheese = cheesePicked;
        wantsExtraCheese = extra;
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
        if (chosenCheese == null) {
            return 0;
        }
        double cheeseCost = 0;
        if (tacoSize == TacoSize.SINGLE) {
            cheeseCost = 0.75;
            if (wantsExtraCheese) {
                cheeseCost += 0.30;
            }
        } else if (tacoSize == TacoSize.THREE_TACO_PLATE) {
            cheeseCost = 1.50;
            if (wantsExtraCheese) {
                cheeseCost += 0.60;
            }
        } else if (tacoSize == TacoSize.BURRITO) {
            cheeseCost = 2.25;
            if (wantsExtraCheese) {
                cheeseCost += 0.90;
            }
        }
        return cheeseCost;
    }

    public double getPrice() {
        return getShellPrice() + getMeatPrice() + getCheesePrice();
    }

    public String getDescription() {
        String details = tacoSize + " - " + shellChoice;
        details += "\n Meats: " + chosenMeat;
        details += "\n Extra meat: " + extraMeat;
        if (chosenCheese != null) {
            details += "\n Cheese: " + chosenCheese;
            if (wantsExtraCheese) {
                details += " (extra)";
            }
        }
        details += "\n Toppings: " + freeToppings;
        details += "\n Sauce: " + chosenSauce;
        if (coveredInSalsaAndQueso) {
            details += "\n Cover in salsa and queso";
        }
        return details;
    }
}
