// Stanley Y. Haw
// 12 - Bobola
// November 17, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] favoriteNumbers = new int[5];
        
        for (int i = 0; i < 5; i++){
            favoriteNumbers[i] = input.nextInt();
        }
        
        System.out.println("Your favorite numbers are:");
        for (int i = 0; i < 5; i++){
            System.out.printf("Number %d: %d%n", i + 1, favoriteNumbers[i]);
        }
    }
}