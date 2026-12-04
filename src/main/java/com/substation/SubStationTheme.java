package com.substation;

public class SubStationTheme {
    /* creating a dedicated class responsible for the application's appearance
     keeps styling separate from the business logic */

    // console colors
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED = "\u001B[31m";
    public static final String BOLD = "\u001B[1m";
    public static final String RESET = "\u001B[0m";


    //    reusable station divider
    public static void printDivider() {
        System.out.println(YELLOW
                + "================================================"
                + RESET);
    }

    //          Sub express train artwork
    public static void printTrain() {

        System.out.println(GREEN + """
                  ___________________________________
                 /  _______________________________  \\
                |  |____|____|____|____|____|____|  |
                |           SUB EXPRESS             |
                |___________________________________|
                    O   O                   O   O
                =====================================
                """ + RESET);
    }

    // reusable welcomeBanner method
    public static void printWelcomeBanner() {

        System.out.println();

        System.out.println(BOLD + YELLOW + "SUB"
                + GREEN + "STATION" + RESET);

        System.out.println(YELLOW + "Next Stop: "
                + GREEN + "Freshness" + RESET);

        System.out.println();

        printTrain();

        System.out.println();
    }

    // Station Heading
    public static void printHeading(String heading) {

        System.out.println();

        printDivider();

        System.out.println(BOLD + YELLOW
                + "  " + heading.toUpperCase()
                + RESET);

        printDivider();

        System.out.println();

    }

    // Reusable Menu Option Formating
    public static void printMenuOption(int number, String label) {

        String color = number == 0 ? YELLOW : GREEN;

        System.out.println("  " + color
                + "[" + number + "]"
                + RESET + " " + label);
    }

    // Home Screen
    public static void printHomeMenu() {
        printHeading("Central Station | Main Terminal");

        printMenuOption(1, "New Order - Board the Sub Express");
        printMenuOption(0, "Exit Station");

        printPrompt("Select an option");
    }

    // Order Screen
    public static void printOrderMenu() {
        printHeading("Platform 01 | Departures");

        printMenuOption(1, "Add Sandwich - Sandwich Workshop");
        printMenuOption(2, "Add Drink - Refreshment Car");
        printMenuOption(3, "Add Chips - Snack Car");
        printMenuOption(4, "Checkout - Ticket Gate");
        printMenuOption(0, "Cancel Order - Return to Central");

        printPrompt("Select an option");
    }

    // customer input prompt
    public static void printPrompt(String message) {
        System.out.println();

        System.out.print(YELLOW
                + "SubStation > "
                + RESET + message + ": ");
    }

    // successful operation
    public static void printSuccess(String message) {
        System.out.println(GREEN
                + "[ GREEN SIGNAL ] "
                + message + RESET);
    }

    // Station Announcement
    public static void printNotice(String message) {
        System.out.println(YELLOW
                + "[ STATION NOTICE ] "
                + message + RESET);
    }

    // error message
    public static void printError(String message) {
        System.out.println(RED
                + "[ RED SIGNAL ] ERROR: "
                + message + RESET);
    }

    // exit screen
    public static void printGoodbye() {

        printHeading("End of the Line");

        System.out.println("Thank you for riding the Sub Express!");

        System.out.println(GREEN
                + "See you at the next stop."
                + RESET);

        printDivider();
    }
}