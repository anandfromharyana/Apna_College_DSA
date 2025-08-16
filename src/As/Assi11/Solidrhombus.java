package As.Assi11;

public class Solidrhombus {
    //     *****
    //    *****
    //   *****
    //  *****
    //******

    public static void rhombus(int s ){


        for (int i = 0 ; i <  s ; i++ ){

            for (int j = 1 ; j<= s -i ; j++ ){
                System.out.print("  ");

            }

            for (int k = 1 ; k<= s ; k++){
                System.out.print("* ");
            }

            for (int l = 1 ; l <= i ; l ++){
                System.out.print("  ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        rhombus(5);
    }

}
