package Le.wedone.L16twoD;

import java.util.Scanner;

public class searching {


    public static void main(String[] args) {
        int matrix[][] = two2Dcreate.matcreate();
        Scanner sc = new Scanner(System.in);

        System.out.println("------------------------");
        System.out.println(" Enter the element to check that element is present or not");
        int find = sc.nextInt() ;

        // simplest method having O(N²)         // 0178 + Alt = Square
//        for (int i = 0 ; i < matrix.length ; i++){
//            for (int j = 0 ; j < matrix[0].length ; j++){
//                if (x == matrix[i][j]){
//                    System.out.print(i+","+j);
//                }
//            }
//        }



        //  another approach if the matrix is sorted

      //  int x = matrix.length -1 ;   // represent the (3,0)

        int xy = 0 ;
        int y = matrix[xy].length-1 ; // represent the (0,3 )

        int compare = matrix[0][y] ;
        int limit = (matrix.length + matrix[0].length ) ;

        for (int i = 0 ; i <= limit; i++){


            if (compare==find){
                System.out.println(" we found it at : " + xy + ","+ y );
                break;
            }else if (compare < find){
                xy = xy + 1 ;

                if (xy >= matrix.length){
                    System.out.println("not found");
                    break;
                }
                compare = matrix[xy][y] ;
            }
            else {

                y = y -1 ;

                if (y < 0){
                    System.out.println("not found");
//                    i = limit+1;
                    break;
                }
                compare = matrix[xy][y];
            }

            System.out.println(compare);

        }
    }
}
