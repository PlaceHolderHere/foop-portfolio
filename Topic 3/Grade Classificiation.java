// Stanley Y. Haw
// 12 - Bobola
// November 17, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int numOfGrades;
        int numPassed = 0;
        int numFailed = 0;
        
        numOfGrades = input.nextInt();
        int[] grades = new int[numOfGrades];
        for (int i = 0; i < numOfGrades; i++){
            grades[i] = input.nextInt();
            
            if (grades[i] >= 75){
                numPassed++;
            }
            else{
                numFailed++;
            }
        }

        System.out.println("Results:");
        System.out.printf("Pass: %d%n", numPassed);
        System.out.printf("Fail: %d%n", numFailed);
        
    }
}