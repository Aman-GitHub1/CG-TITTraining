import java.util.Scanner;

public class AccessRight {
    public  static void check(int code){
        String view = (code & 1) != 0 ? "Yes" : "No";
        String edit = (code & 2) != 0 ? "Yes" : "No";
        String delete = (code & 4) != 0 ? "Yes" : "No";

        System.out.println("Code: "+code + "|View: " +view+ "|Edit: "+edit+"|Delete: "+delete);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();
        if( code > 7 || code < 0){
            System.out.println("Invalid number please enter number between 0 and 7");
            return;
        }
        check(code);

    }
}

