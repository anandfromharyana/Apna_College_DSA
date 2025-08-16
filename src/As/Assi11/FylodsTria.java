package As.Assi11;

public class FylodsTria {
    public static void main(String[] args) {
        int n = 15 ;
        int o = n;
        int x = 1;

        for (int i = 1 ; i <= n-x+1; i++){  // last value of x from the loop should be added  to maintain the occurrence  loop
//            x = x + 1 ; nothing it is
            for (int j = 1 ; j <= i ; j++){
                System.out.print(x+" ");
                x++;

            }
            System.out.println();
        }
    }
}









//              s = s+j;
//            System.out.print(s);