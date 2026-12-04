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
                    showSandwichMenu(order);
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

    // Select a custom or signature sandwich
    public static void showSandwichMenu(Order order) {
        while (true) {
            SubStationTheme.printHeading("SANDWICH WORKSHOP");
            SubStationTheme.printMenuOption(1, "Build Your Own Sandwich");
            SubStationTheme.printMenuOption(2, "BLT Express - $10.50");
            SubStationTheme.printMenuOption(3, "Philly Limited - $10.50");
            SubStationTheme.printMenuOption(0, "Return to Order");
            SubStationTheme.printPrompt("Select your sandwich");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addSandwich(order);
                    return;
                case "2":
                    customizeSignatureSandwich(order, new BLT());
                    return;
                case "3":
                    customizeSignatureSandwich(order, new PhillyCheeseSteak());
                    return;
                case "0":
                    return;
                default:
                    SubStationTheme.printError("Invalid selection.");
            }
        }
    }

    // Customize a fresh signature sandwich before adding it to the order
    public static void customizeSignatureSandwich(Order order, Sandwich sandwich) {
        while (true) {
            SubStationTheme.printHeading("EXPRESS LINE");
            System.out.println(sandwich.getDescription());
            System.out.printf("%nCurrent price: $%.2f%n%n", sandwich.getPrice());

            SubStationTheme.printMenuOption(1, "Add Toppings");
            SubStationTheme.printMenuOption(2, "Remove Toppings");
            SubStationTheme.printMenuOption(3, "Change Toasted Preference");
            SubStationTheme.printMenuOption(4, "Add Sandwich to Order");
            SubStationTheme.printMenuOption(5, "Change Extra Portions");
            SubStationTheme.printMenuOption(0, "Cancel Sandwich");
            SubStationTheme.printPrompt("Select an option");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    ToppingType type = chooseOption(
                            "Choose topping category",
                            Arrays.asList(ToppingType.values()),
                            value -> value.toString(),
                            "Cancel");
                    if (type != null) {
                        addToppings(sandwich, type);
                    }
                    break;
                case "2":
                    removeSignatureTopping(sandwich);
                    break;
                case "3":
                    sandwich.setToasted(!sandwich.isToasted());
                    SubStationTheme.printSuccess("Toasted preference updated!");
                    break;
                case "4":
                    order.addItem(sandwich);
                    SubStationTheme.printSuccess("Sandwich on board!");
                    return;
                case "5":
                    changeExtraPortions(sandwich);
                    break;
                case "0":
                    return;
                default:
                    SubStationTheme.printError("Invalid selection.");
            }
        }
    }

    // Remove an existing topping from the current sandwich
    public static void removeSignatureTopping(Sandwich sandwich) {
        if (sandwich.getToppings().isEmpty()) {
            SubStationTheme.printError("No toppings to remove.");
            return;
        }
        Topping topping = chooseOption(
                "Choose topping to remove",
                sandwich.getToppings(),
                Topping::getDescription,
                "Cancel");
        if (topping != null) {
            sandwich.removeTopping(topping);
            SubStationTheme.printSuccess(topping.getDescription() + " removed!");
        }
    }

    // Replace an existing topping with the customer's new extra quantity
    public static void changeExtraPortions(Sandwich sandwich) {
        if (sandwich.getToppings().isEmpty()) {
            SubStationTheme.printError("No toppings to customize.");
            return;
        }
        Topping topping = chooseOption(
                "Choose topping to customize",
                sandwich.getToppings(),
                Topping::getDescription,
                "Cancel");
        if (topping == null) {
            return;
        }
        int extraQuantity = chooseExtraQuantity();
        Topping updated = new Topping(topping.getName(), topping.getType(), extraQuantity);
        sandwich.removeTopping(topping);
        sandwich.addTopping(updated);
        SubStationTheme.printSuccess("Extra portions updated!");
    }

    // Build a custom sandwich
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

                SubStationTheme.printMenuOption(
                        i + 1, display.apply(options.get(i)));
            }
            SubStationTheme.printMenuOption(0, exitLabel);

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

        // Exclude ingredients already on the sandwich, including presets
        for (Topping topping : sandwich.getToppingsByType(type)) {
            available.removeIf(name -> name.equalsIgnoreCase(topping.getName()));
        }

        if (available.isEmpty()) {
            SubStationTheme.printNotice("No more toppings available in this category.");
            return;
        }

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

        if (order.isEmpty()) {

            SubStationTheme.printError(
                    "Please add a sandwich, drink or chips.");

            return false;
        }

        SubStationTheme.printHeading("TICKET GATE - CHECKOUT");

        System.out.println(order.getOrderDetails());

        while (true) {

            SubStationTheme.printMenuOption(1, "Confirm Order");
            SubStationTheme.printMenuOption(0, "Cancel Order");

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
