import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SpiralClockwise {
    public static void spiral(int [][] matrix){
        List<Integer> result = new ArrayList<>();
        int top = 0;
        int right = matrix.length-1;
        int bottom = matrix.length-1;
        int left = 0;

        while(top <= bottom && left <= right){
            for(int col = left; col <= right; col++){
                result.add(matrix[top][col]);
            }
            top ++;
            // 2. Right column (top -> bottom)
            for (int row = top; row <= bottom; row++) {
                result.add(matrix[row][right]);
            }
            right--;

            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result.add(matrix[bottom][col]);
                }
                bottom--;
            }


            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result.add(matrix[row][left]);
                }
                left++;
            }
        }
        System.out.println("Spiral Order: " + result);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] matrix = new int [3][3];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; i++){
                matrix[i][j] = sc.nextInt();
            }
        }
        spiral(matrix);


    }

}
