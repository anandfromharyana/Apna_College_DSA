package Le.wedone.L16twoD;

//  import java.util.*;


public class Spiral2 {
    public static void main(String[] args) {

       // Spiralmatrix.matrixprint();

//        int i = Spiralmatrix.matrixcreate()[3][0];
//        System.out.println(i);
       // Spiralmatrix o = new Spiralmatrix();

        int matrix[][] =  Spiralmatrix.matrixcreate();
        Spiralmatrix.matrixprint();
        System.out.println();

        int x = 0 ;      // x is for the row calculations
        int y = 0 ;

        int r = matrix.length-1  ;
        int c = matrix[0].length-1  ;


       for (int i = x ; i <= r-x ; i++){
           for (int j = y ; j <= c-y ; j++){

               int rr = r- x ;
               int cc = c - y ;

               if (j != cc && i==x){
                   System.out.print(matrix[i][j]+" ");
               } else if (j == cc ) {

                   for (int k = x ; k <= rr ; k++){

                       if (k != rr ){
                           System.out.print(matrix[k][j]+" ");
                       } else {         // if(k == rr )
                           for (int l =  cc ; cc >= y ; cc--){

                               if (cc != y){
                                   System.out.print(matrix[k][cc] + " ");
                               } else  {    // if (cc == y )

                                   for (int m = k ; m > x ; m--){
                                       System.out.print(matrix[m][cc]+" ");
                                   }
                                   x++;
                                   y++;
                               }
                           }
                       }
                   }
               }
           }
       }
    }
}
