package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Order testOrder = new Order();
        testOrder.addItem(new Drink(Size.SMALL, "Horchata"));
        testOrder.addItem(new Drink(Size.LARGE, "Jamaica"));
        System.out.println("Two drinks total: $" + testOrder.getTotal());

        testOrder.addItem(new ChipsAndSalsa(SalsaType.VERDE));
        System.out.println("with chips total: $" + testOrder.getTotal());

        Taco testTaco = new Taco(TacoSize.SINGLE, ShellType.CORN);
        testTaco.addMeat(MeatType.CARNITAS, true);
        testTaco.addCheese(CheeseType.OAXACA, false);
        testTaco.addFreeToppings(RegularToppings.ONIONS);
        testTaco.addFreeToppings(RegularToppings.ONIONS);
        testTaco.addSauce(SalsaType.VERDE);
        testTaco.setCoveredInSalsaAndQueso(true);

        System.out.println(testTaco.getDescription());
        System.out.println("Taco price:  $" + testTaco.getPrice());

        testOrder.addItem(testTaco);
        System.out.println("Full order total:  $" + testOrder.getTotal());

        UserInterface tacoShop = new UserInterface();
        tacoShop.homeScreen();
    }
}
