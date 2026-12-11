// Stanley Y. Haw
// 12 - Bobola
// October 13, 2026


public class Haw{
    public static void main(String[] args){
        int time = 4000;
        int score1 = 85;
        int score2 = 90;
        int score3 = 78;
        
        int hours = time / 3600;
        int minutes = (time - hours * 3600) / 60;
        int seconds = (time - hours * 3600) % 60;
        System.out.println("4000 seconds = " + hours + " hr " + minutes + " min " + seconds + " sec ");
        
        double average = (score1 + score2 + score3) /  (double) 3;
        System.out.println("Average of 85, 90, 78 = " + average);
        
        System.out.println("Is 4000 even? " + (4000 % 2 == 0));
    }
}