// Stanley Y. Haw
// 12 - Bobola
// October 21, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double discount = 0.8;
        
        String passenger;
        char type = input.next().charAt(0);
        double fare = 13;
        
        if (type == 'S'){
            fare *= discount;
            passenger = "Student";
        }
        else if(type == 'C'){
            fare *= discount;
            passenger = "Senior Citizen";
        }
        else if(type == 'P'){
            fare *= discount;
            passenger = "PWD";
        }
        else{
            passenger = "Regular";
        }
        
        System.out.printf("Passenger: %s%n", passenger);
        System.out.printf("Fare: P%.2f%n", fare);
    }
}