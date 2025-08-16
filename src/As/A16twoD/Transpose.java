package As.A16twoD;
// Write a program to Find Transpose of a Matrix.
// What is Transpose?Transpose of a matrix is the process of swapping the rows to columns.
// For a 2x3 matrix ,
// Matrix
// a11    a12    a13
// a21    a22    a23
// Transposed Matrix
// a11    a21
// a12    a22
// a13    a23
public class Transpose {
    public static void main(String[] args) {

       String [][] matrix = {{"a11" , "a12", "a13"},
                             {"a21" , "a22", "a23"}} ;


       String [][] Tranpose = new String[matrix[0].length][matrix.length];    // in math rows start for 1 but in coding it is from 0

       for (int i = 0 ; i < Tranpose.length ; i++){
           for (int j = 0 ; j <Tranpose[0].length ; j++){
               Tranpose[i][j] = matrix[j][i] ;
           }
       }

       for (int i = 0 ; i < Tranpose.length ; i++){
           for (int j = 0 ; j <Tranpose[0].length ; j++){
                 System.out.print(Tranpose[i][j] +" ");
           }
           System.out.println();
       }

    }
}
