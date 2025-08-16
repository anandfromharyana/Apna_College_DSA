package As.A14Aray;

public class Maxpro {

    public static int profit(int ary[] ){

        int bp = ary[0] ;
        int sp = 0 ;
        int profit = 0 ;

        for (int i = 1 ; i < ary.length-1 ; i++){

            sp = ary[i] ;
            profit = Integer.max(profit,sp-bp);
            bp = Integer.min(bp , ary[i]);

        }

//        profit = max - min ;
//        return max ;

        if (profit> 0){

            return profit;

        }
        else {
            return 0 ;
        }


    }

    public static void main(String[] args) {
        int arr[] = {7, 1, 5, 3, 6, 4} ;
        int arr2[] = {7, 6, 4, 3, 2};


        int x = profit(arr2);

        System.out.println(x);

    }
}
