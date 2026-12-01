package com.pluralsight;

public interface OrderItem {
    // tacos,drinks and chips are all different, but they ALL have a price
    double getPrice();
    String getDescription();
}
