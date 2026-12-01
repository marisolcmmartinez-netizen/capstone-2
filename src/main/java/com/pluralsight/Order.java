package com.pluralsight;
import java.util.ArrayList;

public class Order {
    private ArrayList<OrderItem>itemsOnOrder;

    public Order() {
        itemsOnOrder = new ArrayList<>();
    }
    public void addItem(OrderItem newItem) {
        itemsOnOrder.add(newItem);
    }
    public ArrayList<OrderItem>getItemsOnOrder(){
        return itemsOnOrder;
    }
    public double getTotal(){
        double runningTotal = 0;
        for (OrderItem currentItem : itemsOnOrder) {
            runningTotal += currentItem.getPrice();
        }
        return  runningTotal;
    }
}
