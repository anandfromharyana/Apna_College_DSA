package leet.weleet;

import java.util.Arrays;
import java.util.HashSet;

public class Le75setzero {
    public static void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        HashSet<Integer> Ikey = new HashSet<>();
        HashSet<Integer> Jkey = new HashSet<>();

        for (int i = 0 ; i < m ; i++ ){

            for (int j = 0 ; j<n;j++){
                if (matrix[i][j] == 0){
                    Ikey.add(i);
                    Jkey.add(j);
                }
            }
        }
        for (int i = 0 ; i < m ; i++ ){

            for (int j = 0 ; j<n;j++){

                if ( Ikey.contains(i) || Jkey.contains(j) ) {
                    matrix[i][j] = 0;
                }
            }
        }


    }
    public static void main(String[] args) {
        
        int[][] matrix = {{1,1,1}, {1,0,1}, {1,1,1}};
        System.out.println(Arrays.deepToString(matrix));

        setZeroes(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }
}
