package com.substation;

import java.util.ArrayList;
import java.util.List;

public class Sandwich extends Product {

    private SandwichSize size;
    private Bread bread;
    private boolean toasted;

    private final List<Topping> toppings = new ArrayList<>();

    //    sandwich constructor
    public Sandwich(SandwichSize Size, Bread bread, boolean toasted) {
        super("Sandwich");
        this.size = size;
        this.bread = bread;
        this.toasted = toasted;
    }

    //    getters
    public SandwichSize getSize() {
        return size;
    }

    public Bread getBread() {
        return bread;
    }

    public boolean isToasted() {
        return toasted;
    }

    public List<Topping> getToppings() {
        return List.copyOf(toppings);
    }

    //    setters
    public void setSize(SandwichSize size) {
        this.size = size;
    }

    public void setBread(Bread bread) {
        this.bread = bread;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    //    add a topping to the sandwich
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    //        filter topping by category
    public List<Topping> getToppingsByType(ToppingType type) {
        return toppings.stream()
                .filter(topping -> topping.getType() == type)
                .toList();
    }
}

        calculate the total sandwich price

}


