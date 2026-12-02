package com.substation;

public class Main {
    public static void main(String[] args) {

//        Title - original
//        System.out.println("Welcome to SubStation!");
//        System.out.println("Next Stop: Freshness!");

//        Updated with new SubStationTheme + color feature
        System.out.println(SubStationTheme.YELLOW + "SUB" + SubStationTheme.GREEN + "STATION" + SubStationTheme.RESET); // calling to reset colors

//        Test - System.out.println("No color");


//       displaying slogan colorway
        System.out.println(SubStationTheme.YELLOW + "Next Stop: " + SubStationTheme.GREEN + "Freshness" + SubStationTheme.RESET);

//        welcome banner
        System.out.println();
        SubStationTheme.printTrain();
    }
}

