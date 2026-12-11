// Stanley Y. Haw
// 12 - Bobola
// November 18, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double newPrice;
        CoopItem item = new CoopItem();
        
        item.setName(input.nextLine());
        item.setPrice(input.nextDouble());
        item.setStock(input.nextInt());
        
        newPrice = input.nextDouble();
        
        item.showInfo();
        System.out.println("After price update:");
        item.setPrice(newPrice);
        item.showInfo();
    }
}