// Stanley Y. Haw
// 12 - Bobola
// October 27, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        // Variables
        final int GOAL = 10000;
        Scanner input = new Scanner(System.in);
        int totalSteps = 0;
        int numOfDays;
        int goalCounter = 0;
        int currentDay;
        double averageSteps;
        
        // Input
        numOfDays = input.nextInt();
        int[] stepsPerDay = new int[numOfDays];
        
        // Input per day
        for (int i = 0; i < numOfDays; i++){
            currentDay = input.nextInt();
            stepsPerDay[i] = currentDay;
            totalSteps += currentDay;
            if (currentDay >= GOAL){
                goalCounter++;
            }
        }
        
        averageSteps = (double) totalSteps / numOfDays;
        
        //output
        for (int i = 0; i < numOfDays; i++){
            System.out.printf("Day %d: %d steps%n", i+1, stepsPerDay[i]);
        }
        
        System.out.printf("Total Steps: %d%n", totalSteps);
        System.out.printf("Average Steps: %.2f%n", averageSteps);
        System.out.printf("Days Goal Reached: %d%n", goalCounter);
    }
}