// Stanley Y. Haw
// 12 - Bobola

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int rows;
        int seatsPerRow;
        int seat = 0;
        
        rows = input.nextInt();
        seatsPerRow = input.nextInt();
        
        for (int row = 1; row <= rows; row++){
            System.out.printf("Row %d:", row);
            for (int col = 1; col <= seatsPerRow; col++){
                seat++;
                System.out.printf("%4d", seat);
            }   
            System.out.println();
        }
        
        System.out.printf("Total Seats: %d", seat);
    }
}