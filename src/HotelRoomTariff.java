import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char room = sc.next().toUpperCase().charAt(0);
        int night = sc.nextInt();
        String season = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();
        double baseRate = 0.0;
        switch (room){
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid room type");
                return;
        }
        double nightRate = baseRate;
        if(season.equalsIgnoreCase("Yes")) {
            nightRate += baseRate * 0.25;
        }
        if(weekend.equalsIgnoreCase("Yes")){
            nightRate += 500;
        }
        if(breakfast.equalsIgnoreCase("Yes")){
            nightRate += 350;
        }

        double total = nightRate * night;
        System.out.println("Nightly Rate: "+nightRate);
        System.out.println(night + "-Night total: " + total );

    }
}
