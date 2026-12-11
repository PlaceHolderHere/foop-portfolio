// Stanley Y. Haw
// 12 - Bobola
// October 15, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        // boat: P30 per person each way
        // beach entrance: P150 per person
        // One cottage for the group: P1,500
        
        // Constants
        final double boatFair = 30;
        final double entranceFee = 150;
        final double cottage = 1500;
        
        // Variables
        Scanner input = new Scanner(System.in);
            // inputs
        String leaderName;
        int numOfPeople;
        int inputTravelTimeMinutes;
        double budgetPerPerson;
        
            // outputs
        double boatFare;
        double entranceFees;
        double total;
        double costPerPerson;
        int travelTimeHours;
        int travelTimeMinutes;
        boolean withinBudget;
        
        // Inputs
            // Read Leader's Name
        leaderName = input.nextLine();
        
            // Read number of people
        numOfPeople = input.nextInt();
        
            // Read total travel time in minutes
        inputTravelTimeMinutes = input.nextInt();
        
            // Read budget per person
        budgetPerPerson = input.nextDouble();
        
        // Processings
            // Compute the cost of each item
        boatFare = numOfPeople * boatFair * 2;
        entranceFees = numOfPeople * entranceFee;
            
            // Compute the total cost
        total = boatFare + entranceFees + cottage;

            // Compute the cost per person
        costPerPerson = total / numOfPeople;
        
        // Convert minutes to hours + minutes
        travelTimeHours = (int) (inputTravelTimeMinutes / 60);
        travelTimeMinutes = inputTravelTimeMinutes % 60;
        withinBudget = budgetPerPerson >= costPerPerson;
        
        // Outputs
            // First line must include ""
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        
        // cost table with printf, left aligned item name and right aligned amount
        System.out.printf("Leader: %s%n", leaderName);
        System.out.printf("Group Size: %d%n", numOfPeople);
        System.out.printf("%-14s %12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s %12.2f%n", "Boat Fare", boatFare);
        System.out.printf("%-14s %12.2f%n", "Entrance Fee", entranceFees);
        System.out.printf("%-14s %12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s %12.2f%n", "Total", total);
        System.out.printf("%-14s %12.2f%n", "Per Person", costPerPerson);
        System.out.printf("Travel Time: %d hr %d min %n", travelTimeHours, travelTimeMinutes);
        System.out.printf("Within Budget: %b%n", withinBudget);  // Show whether cost per person is within budget
    }
}