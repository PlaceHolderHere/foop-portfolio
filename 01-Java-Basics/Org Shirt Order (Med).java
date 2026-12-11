// Stanley Y. Haw
// 12 - Bobola
// October 14, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        final int shirtPrice = 285;
        final int shirtsPerPack = 5;
        Scanner input = new Scanner(System.in);
        
        // read shirts ordered
        int shirtsOrdered = input.nextInt();
        input.nextLine();
        
        // read buyer name
        String name = input.nextLine();
        
        // read size (Small, Medium, Large)
        char size = input.next().charAt(0);
        
        // amount buyer has payed so far
        double amountPaid = input.nextDouble();
        
        // computer number of full packs and loose shirts
        int numOfFullPacks = shirtsOrdered / shirtsPerPack;
        int numOfLooseShirts = shirtsOrdered % shirtsPerPack;
    
        // computer total costs 
        double totalCosts = shirtPrice * shirtsOrdered;
        
        // compute percent paid 
        double percentPaid = (amountPaid / totalCosts) * 100;
        
        // compute balance left to pay
        double amountLeft = totalCosts - amountPaid;
        
        // Output
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", size);
        System.out.printf("Shirts: %d%n", shirtsOrdered);
        System.out.printf("Packs of %d: %d%n", shirtsPerPack, numOfFullPacks);
        System.out.printf("Loose Shirts: %d%n", numOfLooseShirts);
        System.out.printf("Total Cost: P%.2f%n", totalCosts);
        System.out.printf("Amount Paid: P%.2f%n", amountPaid);
        System.out.printf("Balance: P%.2f%n", amountLeft);
        System.out.printf("Percent Paid: %d", (int)percentPaid);
        System.out.println("%");
        System.out.printf("Fully Paid: %b%n", amountLeft <= 0);
    }
}