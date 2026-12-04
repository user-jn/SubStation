package com.substation;

public class PhillyCheeseSteak extends Sandwich {

    // constructor for signature Philly sandwich
    public PhillyCheeseSteak() {

        // default
        super(SandwichSize.EIGHT, Bread.WHITE, true);

        // premium toppings
        addTopping(new Topping("Steak", ToppingType.MEAT, 0));
        addTopping(new Topping("American", ToppingType.CHEESE, 0));

        //regular toppings
        addTopping(new Topping("Peppers", ToppingType.REGULAR, 0));

        // sauce
        addTopping(new Topping("Mayo", ToppingType.SAUCE, 0));


    }
    @Override
    public String getDescription() {
        return "Philly Limited\n" + super.getDescription();
    }
}