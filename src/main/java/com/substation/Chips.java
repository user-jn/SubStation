package com.substation;

public class Chips extends Product {

    private String type;

//    constructor
    public Chips(String type) {
        super("Chips");
        this.type = type;
    }

//    getter
    public String getType() {
        return type;
    }

//    setter
    public void setType(String type) {
        this.type = type;
    }

//    fixed price for chips
    @Override
    public double getPrice() {
        return 1.50;
    }

//     product description
    @Override
    public String getDescription() {
        return type + " " + getName();
    }
}
