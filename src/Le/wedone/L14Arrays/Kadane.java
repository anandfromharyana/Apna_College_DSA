package Le.wedone.L14Arrays;

public class Kadane {
// time com = n ^2
    public static void maxi(int ary[]){
        int cs = 0 ;
        int ms = Integer.MIN_VALUE ;      //  = 0 ;


        for (int i = 0 ; i <= ary.length-1 ; i++){
            cs = cs + ary[i];
            if (cs < 0 && i == ary.length-1 ){

                for (int k = 1 ; k <= ary.length-1 ; k++) {

                    ary[k] = Integer.max(ary[k - 1], ary[k]);
                    {
                        ms = ary[k] ;
                    }
                }

            }



            if (cs <= 0 ){
                cs = 0 ;


            }else {
                if(cs > ms){
                    ms = cs ;
                }

            }

        }
        System.out.println(" the max sum of sub array : "+ms);

    }

    public static void main(String[] args) {
        int arry[] = { -11,-27,3,48,-5 } ;
        maxi(arry);

    }


}
//            if( ary[i] < 0 ){
//                cs = 0 ;
//
//            } else {
//                cs = cs + ary[i];
//            }
//
//            if  ( ms < cs ) {
//                ms = cs ;
//            }
