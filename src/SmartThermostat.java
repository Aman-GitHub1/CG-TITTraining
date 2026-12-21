import java.util.Scanner;

public class SmartThermostat {
    public static void checkTemp(char season, int temp) {
        switch (season) {
            case 'S':
                System.out.println("Summer");
                if (temp > 28) {
                    System.out.println("High Cool");
                } else if (temp >= 23) {
                    System.out.println("Eco Cool");
                } else {
                    System.out.println("Fan Only");
                }
                break;
            case 'W':
                System.out.println("Winter");
                if( temp < 16){
                    System.out.println("High Heat");
                } else if (temp <= 22){
                    System.out.println("Eco Heat");
                } else{
                    System.out.println("Fan Only");
                }
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char season = sc.next().toUpperCase().charAt(0);
        int temp = sc.nextInt();
        checkTemp(season, temp);

    }
}
