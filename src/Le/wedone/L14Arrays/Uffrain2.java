package Le.wedone.L14Arrays;

public class Uffrain2 {

    public static void trap(int roof[]){
        int limit = roof.length - 1 ;

        int x = 0 ;   // starting point
        int y = 0 ;   // ending point
        int start = 0 ;  // index of x
        int end = 0 ;   // index of y

        int b = 0 ;   // may be helpful

        int vol = 0 ;


        for (int i = limit ; i >= 0 ; i --){

            if (roof[i] > roof[i-1]){
                end = i ;
                y = roof[i];
                break;
            }

        }

        for (int i = 1 ; i <= end ; i++){



            if (roof[i-1] > roof[i]){

                if (i == end ){

                    if (roof[i- 1] <= roof[end]){

                        x = roof[i-1] ;
                        start = i -1 ;
                        break;
                    }

                }

                for (int j = i +1 ; roof[i-1] <= roof[j] ; j++ ){

                    if ( roof[i-1] <= roof[j]){
                        x = roof[i-1] ;
                        start = i-1 ;

                        b =roof[j] ;   //  may be helpful


                        break;
                    }
                }

//                if (start > 0){
//                    break;
//                }


            }
        }


        System.out.println(x );

        System.out.println(start);

    }


    public static void main(String[] args) {
        int tri[] = {2,3,4,4,3,1,2,1,5,3,6,5,3,2,3,2,1} ;

      //  int a = tri[3] ;

     //   System.out.println(a);

        trap(tri);

    }

}
