package Le.wedone.L14Arrays;

public class UffRain {
    public static void volume(int water[]){

        int limit = water.length - 1 ;
        int start = 0 ;
        int end = 0 ;

        int volu  = 0 ;

        int s = 0 ;   // centre Water support
        int y = 0 ;   // last water  support
        int x = 0 ;   // start water support

        // find the end of water support
        for (int i = limit ;  i >=0 ; i --){
            if(water[i] > water[i-1]){
                end = i ;
                y = water[i] ;
                break;
            }
        }

        // finding the start of water support   and centre of water support
        int ls = end - 1 ;  // limit of start  and last place where the water is present
        for (int i = 0 ; i <= end - 1 ; i++){
//            int a = water[i] ;
//            int b = water[i+1];

            if(water[i] <= water[i+1]){
                continue;
            }
            else  {    //  (water[i] > water[i+1] )

                for (int k = i+1 ; water[k] < water[k+1] ; k++){
                    if(k == end ){

                        if(water[i] > water[end]){
                            x = water[end];
                            // no center , s = 0
                            start = i ;
                            break;
                        }


                    } else if (water[k] >= water[i]) {
                        x = water[i] ;
                        start = i ;
                        s = water[k];
                        break;

                    }

                }
            }

        }


        for (int i = 0 ; i <= end ; i++){

            if (water[i] < water[start]) {
                volu = volu + x - water[i];
            }

        }

        System.out.println("volume : " + volu);
    }



    public static void main(String[] args) {
        int tri[] = {2,3,4,4,3,1,2,1,5,3,6,5,3,2,3,2,1} ;

        volume(tri);

    }
}
