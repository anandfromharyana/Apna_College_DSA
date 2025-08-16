package Le.wedone.L14Arrays;

public class uffrain5 {

    public static int aare(int roof[]){
        int vol = 0 ;

        int l = roof.length-1 ;

        for (int i = 1 ; i <=l ; i++){
            if (roof[i] < roof[i-1]){

                for (int j = i ; j <=l ; j ++){
                    int n = 1 ;

                    if (roof[i-1] <=roof[j]){
                        for (int k = j-1 ; k>= i ; k--) {
                            vol = vol + roof[i-1] - roof[k] ;

                            if (i ==k){
                                i = i+n ;
                                break;
                            }
                            n++;
                        }
                    }


                    if (j==l){
                        int a = 0 ;
                        int xx = 0 ;
                        int xy = 0 ;

                        if(roof[i-1] > roof[l]){

                            j= j - n -1 ;    // may be error  j = i+1 ;

                            for (int x = i +1 ; x <= l ; x++){
                                if (roof[x] >= roof[x-1]){
                                    a = roof[x] ;

                                }else {
                                    a = roof[x-1];
                                }
                            }

                           for (int b = i ; roof[b] == a ; b++ ) {// index of a

                               vol = vol + a - roof[b] ;

                               if (roof[b] == a ) {

                                   j = b ;
                                   break;
                               }

                           }
                        }
                    }

                }
            }
        }



        System.out.println("The water logging units are : ");
        return vol ;
    }


    public static void main(String[] args) {
        int samu [] = { 2,3,4,4,3,1,2,1,5,3,7,5,6,2,3,2,1 };

        aare(samu);
    }
}
