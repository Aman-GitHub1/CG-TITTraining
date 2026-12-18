import java.util.Scanner;

public class Tax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble();
        double rem = income;
        double baseTax = 0.0;
        if (rem > 1200000.0) {
            baseTax += ( rem - 1200000.0) * 0.15;
            rem = 1200000.0;
        }
        if (rem > 700000.0) {
            baseTax += ( rem - 700000.0) * 0.10;
            rem = 700000.0;
        }
        if( rem > 300000.0){
            baseTax += (rem - 300000.0) * 0.05;
            rem = 300000.0;
        }
        double cess = baseTax * 0.04;

        double totalTax = baseTax + cess;
        double inHand = income - totalTax;
        System.out.println(cess);
        System.out.println(totalTax);
        System.out.println(inHand);
    }
}
