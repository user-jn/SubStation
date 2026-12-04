package com.substation;

//    abstract parent class for all products
public abstract class Product implements PricedItem {

    private final String name;

//    constructor
    public Product(String name) {
        this.name = name;
    }

//     getter
    public String getName() {
        return name;
    }

}
