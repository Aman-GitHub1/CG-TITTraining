public class PascalTriangle {
    public static void printTriangle(int row){
        int [][] triangle = new int[row][row];
        for( int i = 0; i < row; i++){
            for(int j = 0; j <= i; j++){
                if( j == 0 || j == i){
                    triangle[i][j] = 1;
                } else {
                    triangle[i][j] = triangle[i - 1][j - 1] + triangle[i - 1][j];
                }
                System.out.print(triangle[i][j] + " ");
            }
            System.out.println();
        }


    }
    public static void main(String[] args) {

    }
}
