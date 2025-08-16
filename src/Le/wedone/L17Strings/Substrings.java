package Le.wedone.L17Strings;

public class Substrings {
//    public static String substring(String str , int inda , int indb){  // this user define function
//         String substr = "" ;
//
//         for (int i = inda ; i<indb ; i++ ){
//             substr += str.charAt(i);
//         }
//         return substr ;
//    }
    public static void main(String[] args) {
        String str = "AnandVerma";
        int a = 1 ;
        int b = 6 ;

//     //   String s =  substring(str,a,b);
       // System.out.println(s);
        System.out.println( str.substring(a,b) ) ;  // this is in built funtion
    }
}
