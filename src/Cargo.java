import java.util.Scanner;

public class Cargo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char zone = sc.next().toUpperCase().charAt(0);
        double weight = sc.nextDouble();
        String hazardous = sc.next();
        String priority = sc.next();
        double rate = 0;
        if(zone == 'N'){
            rate = 12;
        }
        if(zone == 'S'){
            rate = 15;
        }
        if( zone == 'E'){
            rate = 18;
        }
        if(zone == 'W'){
            rate = 14;
        }
        double baseCharge = weight * rate;
        double heavyfee = 0;
        if(weight > 50){
            heavyfee = baseCharge * 0.10;
        }
        double hazardFee = 0;
        if(hazardous.equalsIgnoreCase("Yes")){
            hazardFee = 500;
        }
        double total = baseCharge + heavyfee + hazardFee;
        if(priority.equalsIgnoreCase("Yes")){
            total *= 1.25;
        }
        System.out.println("Base charge " +baseCharge);
        System.out.println("Heavy fee " +heavyfee);
        System.out.println("Hazard fee "+hazardFee);
        System.out.println("Total fee " +total);
    }
}
