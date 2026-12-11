// Stanley Y. Haw
// 12 - Bobola
// December 8, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        final int MAX_PIECES_PER_DAY = 120;
        final double PRICE = 15.00;
        Scanner input = new Scanner(System.in);
        int numOfDays;
        int totalPieces = 0;
        int currentDay;
        double averagePieces;
        int daysSoldOut = 0;
        double totalSales;
        
        numOfDays = input.nextInt();
        int[] sales = new int[numOfDays];
        
        for (int i = 0; i < numOfDays; i++){
            currentDay = input.nextInt();
            sales[i] = currentDay;
            totalPieces += currentDay;
            if (currentDay >= MAX_PIECES_PER_DAY){
                daysSoldOut++;
            }
        }
        
        averagePieces = (double) totalPieces / numOfDays;
        totalSales = totalPieces * PRICE;
        
        // output
        for (int i = 0; i < numOfDays; i++){
            System.out.printf("Day %d: %d pieces%n", i + 1, sales[i]);
        }
        System.out.printf("Total Pieces: %d%n", totalPieces);
        System.out.printf("Total Sales: P%.2f%n", totalSales);
        System.out.printf("Average Per Day: %.2f%n", averagePieces);
        System.out.printf("Sold-Out Days: %d%n", daysSoldOut);
    }
}