package Le.wedone.L16twoD;

import java.util.Scanner;

public class twoarraymemory {

    public static void memory(int matrix[][] ){

        for (int r = 0 ; r < matrix.length; r++){
            for (int c = 0 ; c < matrix[0].length ; c++){
                System.out.print(" ");
                 System.out.print(matrix[r][c] + 10 ) ;//- matrix[c][r]);
                System.out.print(" ");
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the Row of the matrix ");
        int r = sc.nextInt();
        System.out.println(" Enter the column of the matrix ");
        int c = sc.nextInt();

        int matrix[][] = new int[r][c];

        System.out.println("enter the elements of matrix");
       for (int i = 0 ; i < r ; i++ ){
           for (int j = 0 ; j < c ; j++){
               matrix[i][j] = i+j;
           }
       }
       memory(matrix);

    }
}
