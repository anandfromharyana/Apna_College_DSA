package As.Assi11;

public class Diamond {

    public  static  void daimond(int t ){

        int n = t ;
        int m = n/2 ;

        for (int  i = 1 ; i <= n ; i++  ){

            if (i % 2 != 0 ){
                int sp = m +1- i / 2 ;
                for (int k = 1 ; sp > 1 ; k++){
                    System.out.print("  ");
                    sp--;
                }

                for (int j  = 1 ; j<=i ; j++){
                    System.out.print("* ");

                }
            }
            else {
                continue;
            }
            System.out.println();
        }
        for (int  i = n ; i >= 1 ; i--  ){

            if (i % 2 != 0 ){
                int sp = m +1- i / 2 ;
                for (int k = 1 ; sp > 1 ; k++){
                    System.out.print("  ");
                    sp--;
                }

                for (int j  = 1 ; j<=i ; j++){
                    System.out.print("* ");

                }
            }
            else {
                continue;
            }
            System.out.println();
        }

    }


    public static void main(String[] args) {

        int n = 10 ;
        daimond(n);
    }

}
