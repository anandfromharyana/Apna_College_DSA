package Practice.Me;
//  How would you find the sum of all elements in a 2D array in Java?
import java.util.Scanner;

public class array2dsum {

    public static void sum(int matrix[][])  {

      //  Scanner sc = new Scanner(System.in);
        int m = matrix.length ;           // sc.nextInt();
        int n = matrix[0].length ;                 //sc.nextInt();



        int sum = 0 ;

        for (int i = 0 ; i < m ; i++){
            for (int j = 0 ; j < n ; j++){
                System.out.print(matrix[i][j]+ " ");
            }
            System.out.println();
        }

        for (int i = 0 ; i < m ; i++){
            for (int j = 0 ; j < n ; j++){
                sum = matrix[i][j] + sum ;
                // System.out.print(matrix[i][j]+ " ");
            }
            // System.out.println();
        }

        System.out.println(sum);
     }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int m =  sc.nextInt();
         int n =  sc.nextInt();

        int matrix[][] = new int[m][n] ;
        for (int i = 0 ; i < m ; i++){
            for (int j = 0 ; j < n ; j++){
                matrix[i][j] = i+j ;    // = sc.nextInt();
            }
        }

    //   int x = sum(matrix[][]);
            sum(matrix); //  int x =
//        System.out.println(x);
//        for (int i = 0 ; i < 4 ; i++){
//            for (int j = 0 ; j < 4 ; j++){
//                matrix[i][j] = i+j ;    // = sc.nextInt();
//            }
//        }

    }
}
