import java.util.Scanner;

public class TerrainSaddlePoint {
    public static void check(int [][] grid){
        int n = grid.length;
        for(int i = 0; i < n; i++){
            int minVal = grid[i][0];
            int minCol = 0;
            for(int j = 1; j < n; j++){
                if( grid[i][j] < minVal){
                    minVal = grid[i][j];
                    minCol = j;
                }
            }
            boolean isColMax = true;
            for(int k = 0; k < n; k++){
                if(grid[k][minCol] > minVal){
                    isColMax = false;
                    break;
                }
            }
            if(isColMax){
                System.out.println("Saddle point at: " + minVal + "at Row"+ (i +1) + "Col: "+(minCol +1));
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] matrix = new int [3][3];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        check(matrix);

    }
}
