package Le.wedone.L14Arrays;

public class JaiShreeRam {

    public static void Rama(int Ram[]){

        int l = Ram.length -1 ;
        int vol = 0 ;

        for (int i = 1 ; i <= l ; i ++ ) {

            if (Ram[i-1] > Ram[i]){

                for (int j = i ; j <= l; j++){

                    if (Ram[i-1] <= Ram[j] ){

                        int n = 1 ;

                        for (int k = j -1 ; k >= i ; k --){
                            vol = vol + Ram[i-1] - Ram[k] ;
                            n++;
                            if (k==i){
                                i = i+n;
                                break;
                            }
                        }
                    }

                }
            }
        }

        System.out.println(vol);

    }



    public static void main(String[] args) {
        int Ram [] = { 2,3,4,4,3,1,2,1,5,3,7,5,6,2,3,2,1 };

        int height[] = {4,2,0,6,3,2,5 };

     Rama(height);
       // Rama(Ram);
    }
}






//                    if (j == l ){
//
//                        j=i ;
//
//                        int x = 0 ;
//                        int h = 0 ;  // index of x
//
//                        for (int m = j ; m < l ; m++){ //   j-1
//
//                            if (Ram[m+1] > Ram[m]){
//                                x = Ram[m+1];
//                                h = m+1 ;
//                            }else {
//                                x = Ram[m] ;
//                                h = m ;
//                            }
//
//                        }
//
//                        int nn = 1 ;
//
//                        for (int o = i ; o<= h ; o++){
//                            vol = vol + x - Ram[o];
//
//                            nn++;
//
//                            if (o == h){
//
//                                i  = i + nn ;
//                                break;
//
//                            }
//
//                        }
//
//                    }





//                            for( int m = j ; m < l ; m++){
//
//                                if (Ram[m] < Ram[m+1]){
//                                    x = Ram[m+1] ;
//                                    h = m+1;
//
//                                    if (h == l){
//                                        break;
//                                    }
//
//                                }else {
//                                    x =Ram[m] ;
//                                    h = m ;
//                                }
//
//                            }

//
//                        if (j == l){
//
//                            j = i ;  // i -1 may be
//
//                            int x = Ram[j] ;
//                            int h = 0 ;
//
//                            for (int m = j ; m < l ; m ++){
//
//                                if (x <= Ram[m+1] ){
//                                    x = Ram[m+1] ;
//                                    h = m+1 ;
//                                }
//                            }
//
//                            int nn = 1 ;
//                            for (int o = h -1  ; o >= j ; o--){
//
//                                vol = vol + x -  Ram[o] ;
//                                nn++ ;
//                                if (o == j ){
//                                    i = i + nn ;
//                                    break;
//
//                                }
//
//
//                            }
//
//
//
//                        }
