package leet.weleet;

public class Le8atoi {


    public static int myAtoi(String s) {

        int ans = 0 ;
        String te = "";

        boolean nonzero = true ;
        boolean neg = false ;

        for (int i = 0 ; i < s.length() ; i++){

            char x = s.charAt(i);

            if (x==' '){
                continue;
            }
            if (x == '0' && nonzero){
                continue;
            }
            if (x == '-' && !neg){
                neg = true ;
            }

            if (x+0 >57){
                break;
            }

            if (x+0 >= 48 && x <= 57){
                nonzero = false ;
                te = te + x ;
            }



        }

        if (neg){

            try{
                return - Integer.parseInt(te);
            }catch (NumberFormatException e ){
                return Integer.MIN_VALUE;
            }

        }else {
            try{
                return Integer.parseInt(te);
            }catch (NumberFormatException e ){
                return Integer.MAX_VALUE;
            }
        }

    }

    public static void main(String[] args) {

//        String s = " 0000-013370c0d3" ;
//        String s = "2147483648" ;
        String s = "0-1" ;

        System.out.println(myAtoi(s));
    }
}





























// if (neg){
//            if (  Long.parseLong(te.substring(1,te.length()) ) > Integer.MAX_VALUE){
//                return Integer.MIN_VALUE;
//            }else {
//                return - Integer.parseInt(te.substring(1,te.length())) ;
//            }
//        }else {
//             if (Long.parseLong(te.substring(0,te.length()) ) > Integer.MAX_VALUE){
//                return Integer.MAX_VALUE;
//            }else {
//                ans = - Integer.parseInt(te.substring(0,te.length())) ;
//            }
//        }