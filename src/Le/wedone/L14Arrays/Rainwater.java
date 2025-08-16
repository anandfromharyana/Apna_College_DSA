package Le.wedone.L14Arrays;

public class Rainwater {

    public static void rain(int water[]){

        int limit = water.length -1 ;

        int wxd= 1 ;
        int volume = 0 ;

        int x = 0 ;
        int y = 0 ;
        int s = 0 ;
        int l = 0 ;

        for (int ii = limit ; ii >= 0 ; ii --){
            if (water[ii] > water[ii-1]){
                y = water[ii];
                l = ii ;
                break;
            }
        }

        for (int ij = 0 ; ij <= l -1; ij ++) {   // check if  ij is not be grester ij all array ;
            if (water[ij] > water [ij+1]){
                x = water[ij];
                s = ij;
            }
        }

        for( int i = s ; i <= l  ; i++){

            if ( x >= water[i]){
                volume = volume + x - water[i];

            }else {

                for (int k = i ;  k <= l -1; k ++){
                    for ( int j = k ; water[i] >= water[j] ; j++){
                        if (water[i] > water [k]){
                            x = water[i] ; // oooooooo
                        }

                    }
                }
            }
        }

        System.out.println(" volume : " + volume);



    }















    public static void Rain(int water[]){

        int lim = water.length - 1 ;
        int vol = 0 ;
        int x = water[0];
        int l = 0 ;
        int y = 0 ;

        for (int i = lim ; i >=0 ; i--){
            if (water[i] > water[i-1]){
                l = i ;
                y = water[i] ;
                break;
            }
        }
      //  System.out.println(l);

//        while (water[lim] <= water[lim-1]){
//              l = lim ;
//
//                    lim-- ;
//        }
//
//        System.out.println(l);

        for ( int i = 1 ; i <= l ; i ++ ){
            if ( x >=  water[i]){
                vol = vol + x - water[i] ;
            }else {

                for (int k = i+1 ; k <= l -1  ; k ++){

                    if (water[i] <= water[k]){
                        x = water[k];
                        break;
                    }else if (water [i] > water[k]){
                        if (water[k] > water[k+1] && water[k+1] >water[k+2]){
                            x = water[k+1];
                        }

                    }

                }

                  //  x = water[i];
            }

        }

        System.out.println("The total volume of water is collected is : " + vol + " Cubic Unit");


    }

    public static void main(String[] args) {
        int height[] = {4,2,0,6,3,2,5 };

        int trial[] = {2,3,4,4,3,1,2,1,5,3,6,5,3,2,3,2,1} ;

       // Rain(height);

        rain(trial);
    }
}
//4,2,3,1,6,5,8,6,5,3