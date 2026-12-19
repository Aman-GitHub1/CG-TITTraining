import java.util.Scanner;

public class LoanApproval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int creditScore = sc.nextInt();
        int income = sc.nextInt();
        int debt = sc.nextInt();
        if ( creditScore < 600){
            System.out.println("Rejected");
        }
        else if( creditScore >= 750 && debt <= 40){
            System.out.println("Prime");
        } else if (creditScore <= 749 && debt <= 35 && income >= 400000){
            System.out.println("Standard");
        }
        else {
            System.out.println("Manual Review");
        }
    }
}
