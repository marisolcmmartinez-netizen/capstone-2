package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Order testOrder = new Order();
        testOrder.addItem(new Drink(Size.SMALL, "Horchata"));
        testOrder.addItem(new Drink(Size.LARGE, "Jamaica"));
        System.out.println("Two drinks total: $" + testOrder.getTotal());

        testOrder.addItem(new ChipsAndSalsa(SalsaType.VERDE));
        System.out.println("with chips total: $" + testOrder.getTotal());
    }
}
