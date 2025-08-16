package Le.wedone.L16twoD;

public class Digonalmatrix {
    public static void main(String[] args) {

        int matrix[][] = Spiralmatrix.matrixcreate();
        Spiralmatrix.matrixprint();


        // O(n^2)
        int sum1 = 0;  // primary diagonal
        int sum2 = 0;  // secondary diagonal

        for (int i = 0; i <= matrix.length - 1; i++) {

            for (int j = 0; j <= matrix.length - 1; j++) {
                if (i == j) {

                    sum1 = sum1 + matrix[i][j];
                }
                if (i + j == matrix.length - 1) {
                    sum2 = sum2 + matrix[i][j];
                }
            }

        }
        if ((matrix.length) / 2 != 0) {
            sum2 = sum2 - matrix[matrix.length / 2][matrix.length / 2];
        }
        System.out.println("The Left Diagonal Sum = " + sum1);
        System.out.println("The Left Diagonal Sum = " + sum2);

        // O(N)
        int sum = 0;
        for (int i = 0; i <= matrix.length - 1; i++) {

            if (i == i) {

                sum = sum + matrix[i][i];
            }
            if (i != matrix.length - 1 - i) {   //( i + ( matrix.length-1- i) == matrix.length-1  ){ //
                sum = sum + matrix[i][matrix.length - 1 - i];
            }
        }



        System.out.println(sum);
    }
}
