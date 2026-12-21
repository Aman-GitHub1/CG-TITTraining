import java.util.Scanner;

public class QuadraticEquation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextInt();
        double b = sc.nextInt();
        double c = sc.nextInt();

        if( a == 0 ){
            System.out.println("Not a quadratic equation");
            return;
        }
        double d = b*b - 4*a*c;
        if( d > 0){
            double root1 = (-b + Math.sqrt(d))/ (2*a);
            double root2 = (-b - Math.sqrt(d))/ (2*a);
            System.out.println("Discriminat: "+ d);
            System.out.println("Two Real roots");
            System.out.println("Root 1: "+root1);
            System.out.println("Root 2: "+root2);

        } else if ( d == 0){
            double root = -b / (2 *a);
            System.out.println("Discriminant: "+ d);
            System.out.println("One repeated root");
            System.out.println("Root: "+root);
        }
        else {
            System.out.println("Complex (No real root)");

        }
    }
}
