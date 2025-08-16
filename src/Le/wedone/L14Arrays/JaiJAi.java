package Le.wedone.L14Arrays;

public class JaiJAi {

    public static void Rama(int ram[]){

        int l = ram.length -1 ;
        int vol = 0 ;

        for(int i = 0 ; i < l ;i++){

            if (ram[i] > ram[i+1]){
                for (int j = i+1 ; i < l ; j++){ //+1

                    if (ram[i] <= ram[j]){

                        if (i ==j ){

                            break;
                        }


                        int n = 1 ;

                        for (int k = j-1 ; k >=i ; k --){
                            vol = vol + ram[i] - ram[k];  // should not enter thier if we have solved dowanfall graph
                            n++;
                            if (i ==k ){
                                i = i + n ;
                                break;
                            }
                        }



                    }
//
//                     if (j==l   ){
//
//                         j = i ;
//                         int x = 0 ;
//                         int xh = 0 ;
//
//                         for (int h = j + 1 ; h < l ; h++){
//
//                             if (x < ram[h]){
//                                 x = ram[h];
//                                 xh = h ;
//                             }
//
//                         }
//
//                         int n = 1 ;
//                         for (int e = j+1 ; e <= xh ; e++){
//
//                             vol = vol + x - ram[e] ;
//                             n++;
//                             if (xh == e ){
//                                 i = i + n ;            //  i or j ?
//                                 break;
//                             }
//
//                         }
//
//
//                     }

                }
            }


        }

        System.out.println(vol);
        
    }

    public static void main(String[] args) {
        int aum[] = {4,2,0,6,3,2,5} ;
        int tri[] = {2,3,4,4,3,1,2,1,5,3,6,5,3,2,3,2,1} ;

        Rama(aum);
        Rama(tri);
    }
}
