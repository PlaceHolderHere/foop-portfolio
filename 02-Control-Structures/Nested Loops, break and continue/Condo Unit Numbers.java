// Stanley Y. Haw
// 12 - Bobola

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int firstFloor;
        int lastFloor;
        int unitsPerFloor;
        int totalUnits = 0;
        
        // inputs
        firstFloor = input.nextInt();
        lastFloor = input.nextInt();
        unitsPerFloor = input.nextInt();
        
        for (int i = firstFloor; i <= lastFloor; i++){
            if (i == 13){
                continue;
            }
            
            System.out.printf("Floor %d: ", i);
            totalUnits += unitsPerFloor;
            
            for (int j = 1; j <= unitsPerFloor; j++){
                if (j <= 9){System.out.printf("%d0%d ", i, j);}
                else{System.out.printf("%d%d ", i, j);}
            System.out.println();
            }
        }
        System.out.printf("Total Units: %d", totalUnits);
    }
}