// Stanley Y. Haw
// 12 - Bobola
// October 21, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double allowance = input.nextDouble();
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weekly Allowance: P%.2f%n", allowance);
        System.out.printf("Daily Allowance: P%.2f%n", allowance / 5);
    }
}