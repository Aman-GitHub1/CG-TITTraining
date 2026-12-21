import java.util.Scanner;

public class WaterMeterBill {
    public static void charge(int n){
        double charge = 0.0;
        if (n <= 20) {
            charge = n * 15;
        } else if (n <= 50) {
            charge = (20 * 15) + ((n - 20) * 28);
        } else {
            charge = (20 * 15) + (30 * 28) + ((n - 50) * 42);
        }
        double levy = 0.0;
        if (n > 60) {
            levy = charge * 0.12;
        }
        double total = charge + levy;
        if (n < 15) {
            total = Math.max(0.0, total - 100);
        }
        System.out.println(charge);
        System.out.println(levy);
        System.out.println(total);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int usage = sc.nextInt();
        charge(usage);
    }
}
