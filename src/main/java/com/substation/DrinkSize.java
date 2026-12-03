package com.substation;

public enum DrinkSize {

    //    drink sizes and official prices
    SMALL(2.00),
    MEDIUM(2.50),
    LARGE(3.00);

    //    store the price associated with each drink size
    private final double price;

    //    constructor
    DrinkSize(double price) {
        this.price = price;
    }

//    getter for drink size price
    public double getPrice() {
        return price;

    }
}


