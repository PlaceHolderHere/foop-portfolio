// Stanley Y. Haw
// 12 - Bobola

import java.util.Scanner;

public class Haw{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name;
        int sets;
        int reps;
        
        name = input.nextLine();
        sets = input.nextInt();
        reps = input.nextInt();
        
        System.out.printf("Exercise: %s%n", name);
        for (int set = 1; set <= sets; set++){
            System.out.printf("Set %d: ", set);
            
            for (int rep = 1; rep <= reps; rep++){
                System.out.printf("%d ", rep);
            }
            System.out.println();
        }
        System.out.printf("Total Reps: %d", reps * sets);
    }
}