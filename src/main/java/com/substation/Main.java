package com.substation;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;


public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

//        welcome banner
        System.out.println();
        SubStationTheme.printWelcomeBanner();

        showHomeScreen();

    }

    //        home screen
    public static void showHomeScreen() {

        while (true) {

            SubStationTheme.printHomeMenu();

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    showOrderScreen();
                    break;

                case "0":
                    SubStationTheme.printGoodbye();
                    return;

                default:
                    SubStationTheme.printError("Invalid selection.");

            }

        }

    }


    //            customer ordering screen
    public static void showOrderScreen() {

        Order order = new Order();

        while (true) {

            displayOrder(order);

            SubStationTheme.printOrderMenu();

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    addSandwich(order);
                    break;

                case "2":
                    addDrink(order);
                    break;

                case "3":
                    addChips(order);
                    break;

                case "4":
                    if (checkout(order)) {
                        return;
                    }

                    break;

                case "0":
                    SubStationTheme.printNotice(
                            "Order canceled. Returning to Central Station.");
                    return;

                default:
                    SubStationTheme.printError("Invalid selection.");
            }
        }
    }

    // add displayOrder
    public static void displayOrder(Order order) {
        SubStationTheme.printHeading("PASSENGER MANIFEST - CURRENT ORDER");

        if (order.isEmpty()) {
            System.out.println("Your order is currently empty.");
            return;
        }
        System.out.println(order.getOrderDetails());
    }

    // addDrink
    public static void addDrink(Order order) {

        SubStationTheme.printHeading("REFRESHMENT CAR - DRINKS");
        DrinkSize size = chooseOption(
                "Choose drink size",
                Arrays.asList(DrinkSize.values()),
                value -> String.format("%s - $%.2f",
                        value, value.getPrice()),
                "Cancel"
        );

        if (size == null) {
            return;
        }

        String flavor = chooseOption(
                "Choose drink flavor",
                MenuCatalog.drinkFlavors(),
                value -> value,
                "Cancel"
        );
        if (flavor == null) {
            return;
        }
        Drink drink = new Drink(size, flavor);

        order.addItem(drink);

        SubStationTheme.printSuccess("Drink on board!");
    }

    //addChips
    public static void addChips(Order order) {

        SubStationTheme.printHeading("SNACK CAR - CHIPS");

        String type = chooseOption(
                "Choose chip type",
                MenuCatalog.chipTypes(),
                value -> value + " - $1.50",
                "Cancel"
        );
        if (type == null) {
            return;
        }

        Chips chips = new Chips(type);

        order.addItem(chips);

        SubStationTheme.printSuccess("Chips on board!");

    }

    //          addSandwich method
    public static void addSandwich(Order order) {

        SubStationTheme.printHeading("SANDWICH WORKSHOP");

//        bread selection

        Bread bread = chooseOption(
                "Choose bread",
                Arrays.asList(Bread.values()),
                value -> value.toString(),
                "Cancel"
        );
        if (bread == null) {
            return;
        }

        // select sandwich size
        SandwichSize size = chooseOption(
                "Choose sandwich size",
                Arrays.asList(SandwichSize.values()),
                value -> String.format("%d-inch - $%.2f",
                        value.getInches(),
                        value.getBasePrice()),
                "Cancel"
        );

        if (size == null) {
            return;
        }
        // create individual sandwich
        Sandwich sandwich = new Sandwich(size, bread, false);

        // customize each topping category
        for (ToppingType type : ToppingType.values()) {
            addToppings(sandwich, type);
        }

        // toasted preference
        String toasted = chooseOption(
                "Would you like your sandwich toasted?",
                Arrays.asList("Yes", "No"),
                value -> value,
                "Cancel sandwich"
        );

        if (toasted == null) {
            return;
        }
        sandwich.setToasted(toasted.equalsIgnoreCase("Yes"));

        // add completed sandwich to order
        order.addItem(sandwich);

        SubStationTheme.printSuccess("Sandwich on board!");

    }

    // add chooseOption method
    public static <T> T chooseOption(
            String prompt,
            List<T> options,
            Function<T, String> display,
            String exitLabel) {

        while (true) {

            System.out.println("\n" + prompt);

            for (int i = 0; i < options.size(); i++) {

                System.out.println((i + 1) + ") "
                        + display.apply(options.get(i)));
            }
            System.out.println("0) " + exitLabel);

            SubStationTheme.printPrompt("Select an option");

            try {

                int choice = Integer.parseInt(
                        scanner.nextLine().trim());

                if (choice == 0) {
                    return null;
                }

                if (choice >= 1 && choice <= options.size()) {
                    return options.get(choice - 1);
                }

                SubStationTheme.printError("Invalid selection.");

            } catch (NumberFormatException e) {

                SubStationTheme.printError("Please enter a valid number.");
            }
        }
    }

    // Add toppings to the sandwich
    public static void addToppings(
            Sandwich sandwich, ToppingType type) {

        List<String> available = new ArrayList<>(
                MenuCatalog.getToppingsByType(type));

        while (!available.isEmpty()) {

            SubStationTheme.printHeading(type.toString());

            String name = chooseOption(
                    "Select topping",
                    available,
                    value -> value,
                    "Finish category"
            );

            if (name == null) {
                return;
            }

            int extraQuantity = chooseExtraQuantity();

            Topping topping = new Topping(
                    name, type, extraQuantity);

            sandwich.addTopping(topping);
            available.remove(name);

            SubStationTheme.printSuccess(
                    topping.getDescription() + " added!");

            System.out.printf("Topping price: $%.2f%n",
                    topping.getPrice(sandwich.getSize()));

        }
    }

    // Ask customer for extra topping portions
    public static int chooseExtraQuantity() {

        while (true) {

            SubStationTheme.printPrompt(
                    "Enter extra portions (0 for none)");

            try {

                int quantity = Integer.parseInt(
                        scanner.nextLine().trim());

                if (quantity >= 0) {
                    return quantity;
                }

                SubStationTheme.printError(
                        "Quantity cannot be negative.");

            } catch (NumberFormatException e) {

                SubStationTheme.printError(
                        "Please enter a valid number.");
            }
        }
    }

    //    add checkout() method
    public static boolean checkout(Order order) {
            // sandwich is optional, but an order needs a product
        if (order.isEmpty()) {

            SubStationTheme.printError(
                    "Please add a sandwich, drink or chips.");

            return false;
        }

        SubStationTheme.printHeading("TICKET GATE - CHECKOUT");

        System.out.println(order.getOrderDetails());

        while (true) {

            System.out.println("1) Confirm Order");
            System.out.println("0) Cancel Order");

            SubStationTheme.printPrompt("Select an option");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":

                    try {

                        Path receipt = ReceiptWriter.saveReceipt(order);

                        SubStationTheme.printSuccess("Order confirmed. Ticket issued!");

                        SubStationTheme.printNotice("Receipt saved: " + receipt);

                        return true;

                    } catch (IOException e) {

                        SubStationTheme.printError(
                                "Error saving receipt: " + e.getMessage());

                        return false;
                    }

                case "0":

                    SubStationTheme.printNotice(
                            "Order canceled. Returning to Central Station.");

                    return true;

                default:

                    SubStationTheme.printError("Invalid selection.");
            }
        }
    }
}