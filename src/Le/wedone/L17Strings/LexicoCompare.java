package Le.wedone.L17Strings;

public class LexicoCompare {

//    public static int lexico(String str){
//        int result = 0 ;
//
//        for (int i = 0 ; i <str.length()  ; i++){
//            char x =   str.charAt(i) ;
//            int y = (int) x + 1-1;
//            result =+ y ;
//        }
//        return result ;

        public static String lexico(String str , String str1 ){
            String max = "" ;
            int limit = Math.min(str.length() , str1.length()) ;

            for (int i = 0 ; i < limit ; i++){
                if (str.charAt(i) == str1.charAt(i)){

                    if (i == limit -1 ){
                        if ( str.length()  == limit ){
                            return str1 ;
                        } else {   //  if(str1.length() ==limit )
                            return str ;
                        }
                    }

                   // continue;
                }else if ((int)str.charAt(i) < (int)str1.charAt(i)){
                  //  System.out.println((int)str1.charAt(i));
                    max = str1 ;
                    return max ;
                }else if  ((int)str.charAt(i) > (int)str1.charAt(i)){
                   // System.out.println((int)str.charAt(i));
                    max = str ;
                    return max ;
                }
            }

            return max ;
        }

    public static void main(String[] args) {
        String comp1 = "Anand a";
        String comp2 = "Anand b";

        String maxi = " ";

        String large[] = {"mango","apple","banana"};

        for (int i = 0 ; i <large.length ; i++){
            maxi = lexico(maxi,large[i]) ;
        }
        System.out.println(maxi);


    }
}
