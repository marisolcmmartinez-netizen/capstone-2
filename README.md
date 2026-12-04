# 🌮 Taquería El Sol

An ordering app for a taco shop, built in Java. You can build your own taco, add drinks and chips & salsa, check out, and get a receipt saved for every order.

## What It Does
- **Build a taco:** size, shell, meats (with extra), cheeses (with extra), free toppings, sauce, and covered in salsa and queso
- **Add a drink:** small, medium, or large, any flavor
- **Add chips & salsa:** 5 salsas to pick from
- **Checkout:** shows every item and the total
- **Confirm** saves a receipt in `src/main/resources/receipts`
- **Cancel** goes back home without saving

## How to Run
1. Open the project in IntelliJ
2. Run `Main.java`
3. Type the number of your choice at each menu

## How It's Built
- **OrderItem** is an interface. Every item has `getPrice()` and `getDescription()`
- **Taco**, **Drink**, and **ChipsAndSalsa** implement OrderItem
- **Order** keeps every item in one ArrayList and adds up the total
- **UserInterface** has all the menus
- **ReceiptWriter** saves the receipt file
- **Enums** for the fixed choices: Size, TacoSize, ShellType, MeatType, CheeseType, RegularToppings, SalsaType


## What Was Hard
I misinterpreted the "no infinite lettuce" rule. It meant you can't add the same topping over and over, but I thought it meant no extra meat or extra cheese either. 
Once I understood it, I had to change my Taco to use lists so customers could pick more than one meat and still get extra.

