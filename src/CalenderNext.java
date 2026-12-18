import java.util.Scanner;

public class CalenderNext {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String [] parts = input.split("-");
        int day = Integer.parseInt(parts[0].trim());
        int month = Integer.parseInt(parts[1].trim());
        int year = Integer.parseInt(parts[2].trim());

        int maxDays = 31;
        if(month == 4 || month == 6 || month == 9 || month == 11){
            maxDays = 30;
        } else if(month == 2){
            if((year % 4 == 0 && year % 100 != 0) || year % 400 == 0){
                maxDays = 29;
            } else {
                maxDays = 28;
            }
        }
        day =  day +1;
        if (day > maxDays){
            day = 1;
            month = month + 1;
            if( month > 12){
                month = 1;
                year = year +1;
            }
        }
        System.out.println("Next Day:"+day+"-"+month+"-"+year);
    }
}
