package com.substation;

import java.util.Arrays;
import java.util.List;

public class MenuCatalog {

    public static List<String> getToppingsByType(ToppingType type) {

        return switch (type) {

            case MEAT -> Arrays.asList(
                    "Steak",
                    "Ham",
                    "Salami",
                    "Roast Beef",
                    "Chicken",
                    "Bacon"
            );

            case CHEESE -> Arrays.asList(
                    "American",
                    "Provolone",
                    "Cheddar",
                    "Swiss"
            );

            case REGULAR -> Arrays.asList(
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

            case SAUCE -> Arrays.asList(
                    "Mayo",
                    "Mustard",
                    "Ketchup",
                    "Italian",
                    "Thousand Island",
                    "Vinaigrette",
                    "Ranch"
            );

            case SIDE -> Arrays.asList(
                    "Au Jus",
                    "Sauce"
            );
        };
    }

    public static List<String> drinkFlavors() {

        return Arrays.asList(
                "Water",
                "Dr Pepper",
                "Apple Juice",
                "Peach Bellini",
                "7-up",
                "Iced Tea"
        );
    }
    public static List<String> chipTypes() {

        return Arrays.asList(
                "Takis",
                "Funyuns",
                "Salt & Vinegar",
                "Jalapeño",
                "Barbecue",
                "Cheetos"
        );

    }

}
