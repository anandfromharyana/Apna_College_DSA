package As.Assi11;

//import java.util.Scanner;

public class RectanglePattern {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);

        int l = 7  ;
        int b = 5 ;



        for (int i = 1 ; i<=b ; i++ ){

            if (i==1 || i == b){

            for (int j = 1 ; j <= l ; j++){

                    System.out.print("* ");

            }
            System.out.println();

            }else {
                for (int j = 1 ; j <= l ; j++){
                    if (j == 1 || j == l ){
                        System.out.print("* ");
                    }else {
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }

        }

//        second method
//        for(int i = 1 ; i <= b ; i++){
//            for (j = 1 ; j <= l ; j++ ){
//                if
//            }
//        }

    }
}
