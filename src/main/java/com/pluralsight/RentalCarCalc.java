package com.pluralsight;

import java.util.Scanner;

public class RentalCarCalc {

    // Declared variables outside the methods for readability and to avoid having to pass them as arguments between methods
    //Scanner to catch user input
    static Scanner userInput = new Scanner(System.in);
    static String carPickUpDate;
    static int numberOfDays;
    static String roadsideAssistance;
    static String electronicTollTag;
    static String GPS;
    static int age;
    static double totalCost;
    static double costPerDay;
    static double extrasCost;

    // Main method
    public static void main(String[] args) {

        //Nice welcome message that will ask for user age to verify if they are able to rent a car or not
        System.out.print("""
                =====Welcome to Mucci Rentals=====
                
                Enter your age:\s""");
        age = userInput.nextInt();
        userInput.nextLine();

        //Age verification using an if/else statement
        if (age < 18) {
            System.out.println("""
                    You must be 18 years old or older to rent a car.
                    Get an adult to rent one for you.
                    ============ GoodDay ============.
                    """
            );
            System.exit(0);

        }
        else {

            dateAndTime();
        }

    }

    //date time method to ask the user what days they would like to rent the car for and to call the addOns method to ask about add-ons
    public static void dateAndTime() {

        System.out.print("When would you like to pick up a car? (MM/DD/YYYY):  ");
        carPickUpDate = userInput.nextLine();
        System.out.println("\nYou selected " + carPickUpDate + " as your pick up date.\n");

        addOns();

        System.out.print("How many days would you like to rent the car?: ");
        numberOfDays = userInput.nextInt();
        System.out.println("\nYou will have the car for " + numberOfDays + " days.\n");

        calculateTotalCost();

    }

    public static void addOns() {

        roadsideAssistance();
        electronicTollTag();
        GPS();

    }

    //roadside assistance method to ask the user if they would like roadside assistance for the car
    public static void roadsideAssistance() {

        System.out.print("Would you like roadside assistance for $3.95/day? (Y/N): ");
        roadsideAssistance = userInput.nextLine();
        System.out.println("\nYou selected " + roadsideAssistance + " for roadside assistance.\n");
        if (roadsideAssistance.equalsIgnoreCase("Y")) {
            extrasCost += 3.95;
        }
        else {

            extrasCost = 0;
        }
    }

    //electronic toll tag method to ask the user if they would like an electronic toll tag for the car
    public static void electronicTollTag() {

        System.out.print("Would you like an electronic toll tag for $3.95/day? (Y/N): ");
        electronicTollTag = userInput.nextLine();
        System.out.println("\nYou selected " + electronicTollTag + " for Electronic Toll Tag.\n");

        if (electronicTollTag.equalsIgnoreCase("Y")) {
            extrasCost += 3.95;
        }
        else {

            extrasCost = 0;
        }
    }

    //GPS method to ask the user if they would like to have GPS for the car
    public static void GPS() {

        System.out.print("Would you like GPS for $2.95/day? (Y/N): ");
        GPS = userInput.nextLine();
        System.out.println("\nYou selected " + GPS + " for GPS.\n");
        if (GPS.equalsIgnoreCase("Y")) {
            extrasCost += 2.95;
        }
        else {

            extrasCost = 0;
        }
    }

    //Method to calculate the total cost of the car rental based on the number of days and the add-ons selected by the user
    public static void calculateTotalCost() {
        costPerDay = 10.00;
        totalCost = (numberOfDays * costPerDay) + extrasCost;
        System.out.println("\nTotal cost for " + numberOfDays + " days: $" + totalCost);
    }
}
