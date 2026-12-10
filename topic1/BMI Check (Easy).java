// Stanley Y. Haw
// 12 - Bobola
// October 14, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double bmiLowerRange = 18.5;
        final double bmiUpperRange = 25;

        System.out.print("");
        String name = input.nextLine();
        
        System.out.print("");
        double weight = input.nextDouble();

        System.out.print("");
        double height = input.nextDouble();
        double heightMeters = height / 100;
        
        double bmi = weight / (heightMeters * heightMeters);
        boolean isNormalBMI = bmi >= bmiLowerRange && bmi < bmiUpperRange;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", heightMeters);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %b%n", isNormalBMI);
    }
}