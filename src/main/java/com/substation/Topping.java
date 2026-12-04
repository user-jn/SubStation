package com.substation;

public class Topping {

    private String name;
    private ToppingType type;
    private int extraQuantity;

    //    constructor
    public Topping(String name, ToppingType type, int extraQuantity) {
        this.name = name;
        this.type = type;
        setExtraQuantity(extraQuantity);
    }

    //    getters
    public String getName() {
        return name;
    }

    public ToppingType getType() {
        return type;
    }

    public int getExtraQuantity() {
        return extraQuantity;
    }

    //     setters
    public void setName(String name) {
        this.name = name;
    }

    public void setType(ToppingType type) {
        this.type = type;
    }

    public void setExtraQuantity(int extraQuantity) {
        if (extraQuantity < 0) {
            throw new IllegalArgumentException(
                    "Extra quantity cannot be negative.");
        }

        this.extraQuantity = extraQuantity;
    }

    //        calculate topping price based on sandwich size
    public double getPrice(SandwichSize size) {

        return switch (type) {
            case MEAT -> size.getMeatPrice()
                    + (extraQuantity * size.getExtraMeatPrice());

            case CHEESE -> size.getCheesePrice()
                    + (extraQuantity * size.getExtraCheesePrice());

            case REGULAR, SAUCE, SIDE -> 0.00;

        };
    }
//        display topping details
    public String getDescription() {
        if (extraQuantity > 0) {
            return name + " (Extra: " + extraQuantity + ")";
        }
        return name;

    }
}

