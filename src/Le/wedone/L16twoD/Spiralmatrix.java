package Le.wedone.L16twoD;

public class Spiralmatrix {


    public static int[][] matrixcreate() {
        int r = 5 ;
        int c = 5 ;

        int matrix[][] = new int[r][c] ;

        int num = 0 ;

        // creating matrix with values

        for (int i = 0 ; i <= r -1  ; i++){
            for (int j = 0 ; j <=  c-1  ; j++){

                matrix[i][j] = num + 1 ;
                num++;
            }
        }

        return matrix;
    }

    public static void matrixprint(){
        // printing matrix

        matrixcreate();
        int r  = matrixcreate().length;
        int c = matrixcreate()[0].length;

        for (int i = 0 ; i <= r -1  ; i++){
            for (int j = 0 ; j <= c-1 ; j++){

                int mat = matrixcreate()[i][j] ;
                System.out.print( mat +" ");
            }
            System.out.println();
        }
    }


    public static void spiral(){
        // spiral code

       int  matrix[][] = matrixcreate();

        int row =   matrix.length-1 ;  // length of the row of the matrix
        int col =   matrix[0].length-1   ;  // length of the column of the matrix

        int x = 0 ;
        int y = 0 ;

        for (int i = 0 ; i <= row - x ; i++){

            for (int j = y ; j <= col - y ; j++){

                if (j != col-y ){
                System.out.print(matrix[i][j]+ " ");
                }

                if (j == col -y ){

                    for (int k = y ; k <= row -x ; k ++){
                        if (k != row -x ){
                            System.out.print(matrix[k][j]+ " ");
                        }

                        if( k == row -x  ){
                            for(int l = row-x ; l >= x ; l--){

                                if (l != 0 ){
                                    System.out.print(matrix[k][l] + " ");
                                }
                                if (l == 0 ){
                                    y++;
                                    for (int m = row-x ; m >= x  ; m--){
                                        if (m != x ){
                                            System.out.print(matrix[m][l]+" ");
                                        }
                                        if (m == x ){
                                            x++;

                                        }
                                    }

                                }


                            }
                        }
                    }
                }

            }
        }
    }

    public static void main(String[] args) {

        matrixprint();
        System.out.println();
        spiral();

    }
}
