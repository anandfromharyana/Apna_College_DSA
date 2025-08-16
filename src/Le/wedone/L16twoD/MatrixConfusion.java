package Le.wedone.L16twoD;

public class MatrixConfusion {

    public static void main(String[] args) {

        int row = 2 ;
        int col = 5 ;

        int matrix[][] = new int[row][col] ;

        for (int i = 0 ; i < row ; i++){
            for (int j = 0 ; j < col ; j++){
               // matrix[i][j] = i ;
                System.out.print(i + "" + j+" ")  ;

            }
            System.out.println();
        }
        System.out.println();

        System.out.println("This find this row matrix.length " + matrix.length);
        System.out.println("This find this column matrix[0].length " + matrix[0].length);

    }
}
