package As.Assi11;

public class Hollorhombus {

    public static void hollow(int s ){

        for (int i = 0 ; i < s  ; i++){

            for (int j = 1 ; j < s - i ; j++){
                System.out.print("  ");
            }

            for (int k = 1 ; k <=s ; k++){

                if (i == 0 || i ==s-1 || k == 1 || k == s ){
                System.out.print("* ");
                }else System.out.print("  ");
            }

            System.out.println();

        }
    }

    public static void main(String[] args) {
        hollow(5);
    }

}
