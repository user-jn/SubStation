package com.substation;

public class BLT extends Sandwich {

    public BLT() {

        // default sandwich with size, bread, toasted preference
        super(SandwichSize.EIGHT, Bread.WHITE, true);

        //premium toppings
        addTopping(new Topping("Bacon", ToppingType.MEAT, 0));
        addTopping(new Topping("Cheddar", ToppingType.CHEESE, 0));

        //regular toppings
        addTopping(new Topping("Lettuce", ToppingType.REGULAR, 0));
        addTopping(new Topping("Tomato", ToppingType.REGULAR, 0));

        // sauce
        addTopping(new Topping("Ranch", ToppingType.SAUCE, 0));

    }
    @Override
    public String getDescription() {
        return "BLT Express\n" + super.getDescription();
    }
}
