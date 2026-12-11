// Stanley Y. Haw
// 12 - Bobola

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        String itemName;
        double itemPrice;
        double weeklySavings;
        int numOfWeeks = 0;
        double amountSaved = 0;
        Scanner input = new Scanner(System.in);
        
        // Inputs
        itemName = input.nextLine();
        itemPrice = input.nextDouble();
        weeklySavings = input.nextDouble();
        
        do{
            amountSaved += weeklySavings;
            numOfWeeks += 1;
            System.out.printf("Week %d: P%.2f%n", numOfWeeks, amountSaved);
        }while (amountSaved < itemPrice);
        
        System.out.printf("Item: %s%n", itemName);
        System.out.printf("Weeks Needed: %d%n", numOfWeeks);
        System.out.printf("Extra Money: P%.2f%n", amountSaved - itemPrice);
        
    }
}