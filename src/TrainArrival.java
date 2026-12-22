import java.util.Scanner;

public class TrainArrival {
    public static void calculate(int h, int m, int d) {
        int totalMin = (h * 60 + m) + d;
        int remaingMin = totalMin % 1440;
        int hours = remaingMin / 60;
        int minutes = remaingMin % 60;
        System.out.println(hours +":"+minutes);
        int day = totalMin / 1440;
        System.out.println(day);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hours = sc.nextInt();
        int minutes = sc.nextInt();
        int duration = sc.nextInt();
        calculate(hours, minutes, duration);
    }
}
