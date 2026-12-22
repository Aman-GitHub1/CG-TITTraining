import java.util.Scanner;

public class ParcelDelivery {
    public static void check (String f, String p, String e , int d){
        int score = 0;
        if(f.equalsIgnoreCase("YES")){
            score += 40;
        }
        if ( p.equalsIgnoreCase("YES")){
            score += 50;
        }
        if (e.equalsIgnoreCase("YES")){
            score += 30;
        }
        if ( d > 200){
            score += 20;
        }
        System.out.println("Priority Score: "+score);
        if ( score >= 80){
            System.out.println("Tier-1 Urgent");
        } else if ( score >= 40) {
            System.out.println("Tier-2 Fast");
        } else {
            System.out.println("Standard");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fragile = sc.next().toUpperCase();
        String perishable = sc.next().toUpperCase();
        String express = sc.next().toUpperCase();
        int d = sc.nextInt();
        check(fragile, perishable, express, d);
    }
}
