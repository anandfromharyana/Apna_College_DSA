package As.Assi11;

public class InvertedPyrimind {
    public static void main(String[] args) {

        int a = 4 ;
        int b = a - 1 ;

         for (int i = 1 ; i<= a ; i++){
             for (int j = b ; j >=i ; j--){
                 System.out.print("  ");
             }
             for (int k = 1 ; k <=i ; k++){
                 System.out.print("* ");
             }
             System.out.println();
         }
    }
}
