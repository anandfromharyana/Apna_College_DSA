package Le.wedone.L16twoD;

import java.util.Scanner;

public class two2Dcreate {

    public static int[][] matcreate(){
        Scanner sc = new Scanner(System.in);
        System.out.print("row : ");
        int m = sc.nextInt();  // matrix[0].length   m is row of the matrix  // 4 ;
        System.out.print("col : ");
        int n = sc.nextInt(); // matrix.length       n is the column of the matrix   3 ;  //

        int matrix[][] = new int[m][n];

        int num = 10 ;

        for(int i = 0 ; i< m ; i++ ){

            for (int j = 0 ; j < n ; j++){
//                System.out.print("(" + i +","+ j+")" + " : " );
//                matrix[i][j]  = sc.nextInt();
                matrix[i][j]  = num;
                num++;

            }
        }

        for (int i = 0 ; i < m  ; i++){
            for (int j = 0 ; j < n ;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        return matrix;
    }
    public static void main(String[] args) {
        matcreate();
    }
}

//public static void main(String[] args) {
//
//        // Declare a 2D array of integers
//        int[][] matrix;
//
//// Initialize the 2D array with a specific number of rows and columns
//        int m = 2;
//        int n = 3;
//        matrix = new int[m][n];
//
//// Populate the elements in the 2D array
//        matrix[0][0] = 1;
//        matrix[0][1] = 2;
//        matrix[0][2] = 3;
//        matrix[0][3] = 4;
//        matrix[1][0] = 5;
//        matrix[1][1] = 6;
//        matrix[1][2] = 7;
//        matrix[1][3] = 8;
//        matrix[2][0] = 9;
//        matrix[2][1] = 10;
//        matrix[2][2] = 11;
//        matrix[2][3] = 12;
//
//
//// Access an element in the 2D array
////     int element = matrix[1][2]; // This will give you the value 7
//
////















//
//        matrix[0][0] = 1 ;
//        matrix[0][1] = 1 ;
//        matrix[0][2] = 1 ;
//        //matrix[0][3] = 1 ;
//        matrix[1][0] = 1 ;
//        matrix[1][1] = 1 ;
//        matrix[1][2] = 1 ;
//      //  matrix[1][3] = 1 ;
//        matrix[2][0] = 1 ;
//        matrix[2][1] = 1 ;
//        matrix[2][2] = 1 ;
//     //   matrix[2][3] = 1 ;
//        matrix[3][0] = 1 ;
//        matrix[3][1] = 1 ;
//        matrix[3][2] = 1 ;
//     //   matrix[3][3] = 1 ;
////        matrix[4][0] = 1 ;
////        matrix[4][1] = 1 ;
////        matrix[4][2] = 1 ;
////        matrix[4][3] = 1 ;
