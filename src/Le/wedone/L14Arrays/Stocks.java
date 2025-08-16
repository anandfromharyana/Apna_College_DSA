package Le.wedone.L14Arrays;

public class Stocks {

    public static int profit(int price[]){
        int fyda = 0 ;
        int bp = price[0] ;
        int sp = 0 ;


        for (int i = 1 ; i <= price.length-1 ; i ++){
             sp = price[i];
            fyda =  Integer.max(fyda ,sp - bp);
            bp = Integer.min(bp , price[i-1]) ;
         }


        return fyda ;
    }

    public static void main(String[] args) {
        int price[] = {7,1,5,3,6,4} ;
        int [] pp = {7,3,5,3,6,4,10,2,6} ;
        int y = profit(pp);
        System.out.println(y);

       int x =  profit(price);
        System.out.print(x);
    }
}
