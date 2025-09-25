package com.pluralsight;

public class Receipt {

    public static void main(String[] args) {

        //create variables for an item name and an item price
        String shoes = "shoes";
        double itemPrice = 129.99;

        //create a quantity variable
        int quant = 5;

        //print out a sentence describing what we bought, how many, and the price
        System.out.println("You bought " + quant + " " + shoes + " for " + "$" + itemPrice);
    }
}
