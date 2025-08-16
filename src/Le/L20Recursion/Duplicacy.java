package Le.L20Recursion;

public class Duplicacy {
    public static String  dupli(String  str , int i){
//        StringBuilder strb = new StringBuilder(str.charAt(i)) ;
        String strr = new String();
        strr = strr+str.charAt(i) ;
        if (i==str.length() -1 ){
            return strr ;
        }

        return dupli(str,i+1) ;
    }
    public static void main(String[] args) {

        String ss = "appnnacollege" ;
        System.out.println(dupli(ss ,0));
    }
}
