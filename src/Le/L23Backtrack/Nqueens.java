package Le.L23Backtrack;
// knights problem
public class Nqueens {

    static int count = 0 ;
    public static void nquen(char board[][],int row){

        for (int j = 0 ; j < board.length;j++){

            if (row == board.length){
//                printboard(board);
                count++ ;
                return;
            }
            if (safed(board,row,j) ){
                board[row][j] = 'Q';
                nquen(board,row+1);
                board[row][j] = '*';

            }
        }

    }

    public static boolean safed(char board[][], int row , int col){
        for (int i = row -1 ; i >= 0 ; i--){
            if (board[i][col]=='Q'){
                return false ;
            }
        }

        for (int i = row-1 , j = col-1 ; i >=0 && j >=0 ; i--,j-- ){
            if (board[i][j] == 'Q'){
                return  false ;
            }
        }
        for (int i = row-1 , j = col+1 ; i >=0 && j <board.length ; i--,j++ ){
            if (board[i][j] == 'Q'){
                return  false ;
            }
        }
        return true ;

    }


    public static void printboard(char board[][]){
        int n = board.length ;
        for (int i = 0 ; i<n ; i++){
            for (int j = 0 ; j < n ; j++){
                 System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();

    }

    public static void main(String[] args) {
        int n = 15 ;
        char board[][]= new char[n] [n];

        for (int i = 0 ; i<n ; i++){
            for (int j = 0 ; j < n ; j++){
                board[i][j]= '*';
            }
         }
        nquen(board,0);
        System.out.println(count);

    }
}
