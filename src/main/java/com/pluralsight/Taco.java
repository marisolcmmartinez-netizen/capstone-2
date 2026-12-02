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
    private ArrayList<SalsaType> chosenSauce;
    private boolean coveredInSalsaAndQueso;

    public Taco(TacoSize tacoSize, ShellType shellChoice) {
        this.tacoSize = tacoSize;
        this.shellChoice = shellChoice;
        freeToppings = new ArrayList<>();
        chosenSauce = new ArrayList<>();
    }

    public void setMeat(MeatType meatPicked, boolean extra) {
        chosenMeat = meatPicked;
        wantsExtraMeat = extra;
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
        if (chosenMeat == null) {
            return 0;
        }
        double meatCost = 0;
        if (tacoSize == TacoSize.SINGLE) {
            meatCost = 1.00;
            if (wantsExtraMeat) {
                meatCost += 0.50;
            }
        } else if (tacoSize == TacoSize.THREE_TACO_PLATE) {
            meatCost = 2.00;
            if (wantsExtraMeat) {
                meatCost += 1.00;
            }
        } else if (tacoSize == TacoSize.BURRITO) {
            meatCost = 3.00;
            if (wantsExtraMeat) {
                meatCost += 1.50;
            }
        }
        return meatCost;
    }

    public double getCheesePrice() {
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
}
