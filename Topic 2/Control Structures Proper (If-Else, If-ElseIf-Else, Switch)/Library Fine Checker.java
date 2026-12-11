// Stanley Y. Haw
// 12 - Bobola
// October 21, 2026

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        double ratePerDay;
        double fine;
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        char type = input.next().charAt(0);
        int days = input.nextInt();
        String borrowingStatus = "Allowed";
        
        if (type == 'R') {
            ratePerDay = 20.00;
        }
        else if (type == 'F') {
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        
        fine = ratePerDay * days;
        if (fine >= 100){
            borrowingStatus = "Suspended";
        }
        
        System.out.printf("Borrower: %s%n", name);
        System.out.printf("Days Overdue: %d%n", days);
        System.out.printf("Fine: P%.2f%n", fine);
        System.out.printf("Borrowing: %s%n", borrowingStatus);
    }
}