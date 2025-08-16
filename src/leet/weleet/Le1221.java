package leet.weleet;

public class Le1221 {
    public static int balancedStringSplit(String s) {

        int n = 0 ;

        for (int i = 0 ; i <s.length() ; i = i+2){

            String temp = s.substring(i,s.length());
            int lc = 0;
            int rc = 0 ;

            for (int j = 0 ; j < temp.length() ; j++){
                if (temp.charAt(j) == 'L'){
                    lc++;
                }else {
                    rc++;
                }

            }

            if (lc == rc){
                n++;
            }

        }

        return n ;
    }
    public static void main(String[] args) {
        String s = "RLLLLRRRLR" ;
        System.out.println(balancedStringSplit(s));
    }
}



//int n = 0 ;
//        for (int i = 0; i < s.length(); i++) {
//int Lounty = 0 ;
//char c =  s.charAt(i);
//
//            while (s.charAt(i) == c ){
//
//Lounty++;
//        System.out.println(c+"  "+ i+" "+Lounty);
//i++;
//        if (i >= s.length() ){
//        break;
//        }
//        }
//        if (i >= s.length() ){
//        break;
//        }
//int Rounty = 0 ;
//
//c =  s.charAt(i);
//            while (s.charAt(i) == c  ){
//
//Rounty++;
//        System.out.println(c+"  "+ i+" "+ Rounty);
//i++;
//
//        if (i >= s.length() ){
//        break;
//        }
//        }
//i--;
//
//        if (Lounty >=Rounty  ){
//n++;
//        }
//
//
//        }
//
