import java.util.Scanner;

public class ScoreHonorsConverter {
    public static void converter(int m1, int m2, int m3){
        double percentage = (double) ((m1 + m2 + m3) / 300.0) * 100;
        System.out.println("Percentage: " + percentage);
        double score = percentage / 10;
        System.out.println("Score: "+ score);
        int min = Math.min(m1, Math.min(m2, m3));
        if ( min < 40 || score < 4.0) {
            System.out.println("Fail");
        } else if (score >= 8.5 && min >= 50){
            System.out.println("First Division with Distinction");
        } else if (score >= 6.0) {
            System.out.println("First Division");
        } else{
            System.out.println("Pass");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks1 = sc.nextInt();
        int marks2 = sc.nextInt();
        int marks3 = sc.nextInt();
        converter(marks1, marks2, marks3);

    }
}
