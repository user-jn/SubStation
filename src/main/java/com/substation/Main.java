package com.substation;

import java.util.Scanner;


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

        while (true) {

            SubStationTheme.printOrderMenu();

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    System.out.println("Add Sandwich");
                    break;

                case "2":
                    System.out.println("Add Drink");
                    break;

                case "3":
                    System.out.println("Add Chips");
                    break;

                case "4":
                    System.out.println("Checkout");
                    break;

                case "0":
                    return;

                default:
                    SubStationTheme.printError("Invalid selection.");


            }
        }

    }

}

