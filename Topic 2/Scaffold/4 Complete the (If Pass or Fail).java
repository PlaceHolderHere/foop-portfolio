// Stanley Y. Haw
// 12 - Bobola
// October 21, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        int grade = input.nextInt();
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Grade: %d%n", grade);
        
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
        }
        else {
            System.out.println("Remarks: Failed");
        }
    }
}