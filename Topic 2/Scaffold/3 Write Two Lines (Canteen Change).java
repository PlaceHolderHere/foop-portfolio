// Stanley Y. Haw
// 12 - Bobola
// October 21, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        double price = input.nextDouble();
        int quantity = input.nextInt();
        double payment = input.nextDouble();
        double cost = price * quantity;
        
        System.out.printf("Total: P%.2f%n", cost);
        System.out.printf("Cash: P%.2f%n", payment);
        System.out.printf("Change: P%.2f%n", payment - cost);
    }
}