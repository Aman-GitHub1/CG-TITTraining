import java.util.Scanner;

public class GridRotator {
    public static void rotate(int [][] grid){
        int n = grid.length;
        for(int i = 0; i < n; i++){
            for(int j =i + 1; j < n; j++){
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n / 2; j++){
                int temp = grid[i][j];
                grid[i][j] = grid[i][n - 1 -j];
                grid[i][n - 1 -j] = temp;
            }
        }
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println(); // Moves to the next line after each row
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] matrix = new int [3][3];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; i++){
                matrix[i][j] = sc.nextInt();
            }
        }
        rotate(matrix);
    }
}
