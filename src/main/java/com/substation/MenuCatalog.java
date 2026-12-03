package com.substation;

import java.util.Arrays;
import java.util.List;

public class MenuCatalog {

//    available premium meat toppings
    private static final List<String> MEATS = Arrays.asList(
        "Steak",
        "Ham",
        "Salami",
        "Roast Beef",
        "Chicken",
        "Bacon"
);

//    available premium cheese toppings
    private static final List<String> CHEESES = Arrays.asList(
        "American",
        "Provolone",
        "Cheddar",
        "Swiss"
);
//    available regular toppings
    private static final List<String> REGULAR_TOPPINGS = Arrays.asList(
        "Lettuce",
        "Peppers",
        "Onions",
        "Tomatoes",
        "Jalapenos",
        "Cucumbers",
        "Pickles",
        "Guacamole",
        "Mushrooms"
);
//        available sauces
    private static final List<String> SAUCES = Arrays.asList(
        "Mayo",
        "Mustard",
        "Ketchup",
        "Italian",
        "Thousand Island",
        "Vinaigrette"
);
//        available sides
    private static final List<String> SIDES = Arrays.asList(
        "Au Jus",
        "Sauce"
);

//     This method accepts a ToppingType and returns the corresponding collection. List.copyOf() prevents other classes from modifying our catalog through the returned list.
    public static List<String> getToppings(ToppingType type) {

        return List.copyOf(switch (type) {
            case MEAT -> MEATS;
            case CHEESE -> CHEESES;
            case REGULAR -> REGULAR_TOPPINGS;
            case SAUCE -> SAUCES;
            case SIDE -> SIDES;

        });
    }

}
