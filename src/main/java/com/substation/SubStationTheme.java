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
                |=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=
                """ + RESET);
    }

        // Substation route map
    public static void printStationMap() {
        System.out.println(GREEN
                + "  O==============O==============O"
                + RESET);

        System.out.println(
                "Central       Platform 01     Ticket Gate");

        System.out.println();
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

        System.out.println(GREEN
                + "[ SERVICE ACTIVE ]" + RESET);

        System.out.println();
        printStationMap();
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




//        display company name
        System.out.println(SubStationTheme.YELLOW + "SUB" + SubStationTheme.GREEN + "STATION" + SubStationTheme.RESET);

//       display company slogan
        System.out.println(SubStationTheme.YELLOW + "Next Stop: " + SubStationTheme.GREEN + "Freshness" + SubStationTheme.RESET);

//        design change spacing
        System.out.println();

//        call the existing train artwork method in/ so we use it for the welcome banner and made a reusable method to call
        printTrain();
    }

//        new reusable method for consistent styling across screens
    public static void printHeading(String heading) {
        System.out.println(YELLOW + "========== " + heading + " ==========" + RESET);

    }

//    building home menu - method can be called
    public static void printHomeMenu() {

//        can reuse existing heading method
        printHeading("CENTRAL STATION");

//         display menu options
        System.out.println("1) New Order");
        System.out.println("0) Exit");

//        prompt the user for selection
        System.out.println();
        System.out.print("Select an option: ");

    }
//         now creating printOrderMenu method for platform 1
    public static void printOrderMenu() {
//        reusing station heading method
        printHeading("Platform 01");

        System.out.println();

//        display available order options
        System.out.println("1) Add Sandwich");
        System.out.println("2) Add Drink");
        System.out.println("3) Add Chips");
        System.out.println("4) Checkout");
        System.out.println("0) Cancel Order");

//        prompt user selection
        System.out.println();
        System.out.println("Select an option: ");
    }
//        goodbye method
    public static void printGoodbye() {

//        resuing station heading method
        printHeading("END OF THE LINE");

        System.out.println("Thank you for riding the sub Express!");
        System.out.println("See you at the next Stop!");
    }

//        creating reusable ask user prompt method
    public static void printPrompt(String message) {

        System.out.println();
        System.out.println(message + ": ");
    }

    // Reusable method for displaying error messages
    public static void printError(String message) {
        System.out.println(RED + "ERROR: " + message + RESET);
    }
}