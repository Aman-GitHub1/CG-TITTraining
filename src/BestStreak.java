import java.util.Scanner;

public class BestStreak {
    public static void max (int [] arr){
        int currentSum = arr[0];
        int maxSum = arr[0];
        for(int i = 0; i < arr.length; i++){
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(currentSum, maxSum);
        }
        System.out.println("Best unbroken streak: "+ maxSum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

    }
}