package Le.L18Bits;

public class ithbit {
    public static void  main(String[] args) {
        int  i = 3 ;
        int bitmask =  1<< i ;
        int num = 15 ;
        if ((15 & bitmask) == 0 ){
            System.out.println(0);
        }else {
            System.out.println(1);
        }
     }
}
