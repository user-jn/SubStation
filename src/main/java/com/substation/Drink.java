package com.substation;

public class Drink extends Product {

    private DrinkSize size;
    private String flavor;

//  constructor
    public Drink(DrinkSize size, String flavor) {
        super("Drink");
        this.size = size;
        this.flavor = flavor;
    }
//    getters
    public DrinkSize getSize() {
        return size;
    }
    public String getFlavor() {
        return flavor;
    }

//    setters
    public void setSize(DrinkSize size) {
        this.size = size;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

//    retrieve price from DrinkSize enum
    @Override
    public double getPrice() {
        return size.getPrice();
    }

//    display all drink details
    @Override
    public String getDescription() {
        return size + " " + flavor + " " + getName();

    }
}
