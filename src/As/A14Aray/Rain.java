package As.A14Aray;
//Given n non-negative integers representing an elevation map where the width of
//each bar is 1, compute how much water it can trap after raining.
public class Rain {



    public static void Trap(int trap[]){

        int li = trap.length-1 ;

        int rmax = 0;
        int lmax = 0 ;
        int area = 0 ;

//        for(int i = 0 ; i <= li ; i++){
//            if (rmax < trap[i]){
//                rmax = trap[i] ;
//                System.out.println(rmax);
//                System.out.println( " k = "+i);
//
//            }
//        }


        for (int i = 0 ; i <= trap.length-1 ; i++){

            for (int k = i ; k <= trap.length-1 ; k++){
                if (rmax < trap[k] ){
                    if (k==i) {
                        rmax = trap[i] ;

                        continue;
                    }

                    rmax = trap[k];
                    System.out.println(rmax);
                }

            }

            for (int j = i ; j >=0 ; j--){
                if ( lmax > trap[j] ){
                    if (j==i){
                        lmax = 0 ;
                        continue;
                    }
                    lmax = trap[j];
                }

            }



//            int l = Integer.min(lmax,rmax);
//
//            area = l - trap[i] ;


        }
      //  System.out.println(area);


    }



    public static void main(String[] args) {
        int water[] = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int water2[] = {4, 2, 0, 3, 2, 5};

          Trap(water2);

        //System.out.println(x);

    }
}
