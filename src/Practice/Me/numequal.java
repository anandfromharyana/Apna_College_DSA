package Practice.Me;

public class numequal {

    public static void factor1(int no1 ){
        int i ;
        for (  i = 2 ; no1 != 1 ; i++){

            if (no1 % i == 0 ) {
                System.out.println(i);
                no1 = no1 / i;
                i = i - 1;
            }
        }
    }

    public static void main(String[] args) {

        int a = 90;
        factor1(a);

//        for (int i = 1 ; 0  ; i++){
//
//            int rem = factor1(a) / 10 ;
//
//            System.out.println(rem);
//
//            factor1(a) = rem ;



    }

}
