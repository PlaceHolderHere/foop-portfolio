// Stanley Y. Haw
// 12 - Bobola
import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int choice = 0;
        Boolean running = true;
        double balance;
        double incomingBalance;
        double outBalance;
        
        balance = input.nextDouble();
        
        while (running){
            choice = input.nextInt();
            switch (choice){
                case 1:
                    incomingBalance = input.nextDouble();
                    balance += incomingBalance;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", incomingBalance, balance);
                    break;
                case 2:
                    outBalance = input.nextDouble();
                    if (balance >= outBalance){
                        balance -= outBalance;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", outBalance, balance);
                    }
                    else{
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
        
        System.out.printf("Final Balance: P%.2f%n", balance);
    }
}