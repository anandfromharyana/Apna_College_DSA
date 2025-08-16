package leet.weleet;

import java.util.Arrays;

public class Le48rotate {
    public static void rotate(int[][] matrix) {


        


        int trix[][] = new int[matrix.length] [matrix.length];

        for (int i = 0 ; i <matrix.length;i++){

            for (int j = 0 ; j <matrix.length;j++){
                trix[matrix.length-i-1][j] = matrix[matrix.length-j-1][matrix.length-i-1];
            }

        }
        for (int i = 0 ; i <matrix.length;i++){

            for (int j = 0 ; j <matrix.length;j++){
                 matrix[i][j] = trix[i][j];
            }

        }
     }
    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        rotate(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }
}