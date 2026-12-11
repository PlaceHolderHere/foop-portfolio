// Stanley Y. Haw
// 12 - Bobola
// October 14, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        final int writtenWorkWeight = 20;
        final int performanceTaskWeight = 50;
        final int examWeight = 30;
        final int passingRate = 75;
        Scanner input = new Scanner(System.in);
        
        System.out.print("What is your name? ");
        String name = input.nextLine();
        
        System.out.print("What is your WW averge? ");
        double writtenWorkAvg = input.nextDouble();
        
        System.out.print("What is your PT averge? ");
        double perfomanceTaskAvg = input.nextDouble();
        
        // Calculating Scores
        double writtenWorkScore = (writtenWorkAvg / 100) * writtenWorkWeight;
        double performanceTaskScore = (perfomanceTaskAvg / 100) * performanceTaskWeight;

        // Partial Score (no exam)
        double partialScore = writtenWorkScore + performanceTaskScore;
        
        // Score with 75 sa exam
        double examScoreNeeded = ((passingRate - partialScore) * 100) / examWeight;
        
        double scoreWithPassingExam = partialScore + (passingRate / 100) * examWeight;
        
        // Score with 100 sa exam
        double scoreWithPerfectExam = partialScore + examWeight;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", writtenWorkAvg);
        System.out.printf("Performance Task: %.2f%n", perfomanceTaskAvg);
        System.out.printf("Grade Before Exam: %.2f%n", partialScore);
        System.out.printf("Exam Score Needed: %.2f%n", examScoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f%n", scoreWithPerfectExam);
    }
}