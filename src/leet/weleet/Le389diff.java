package leet.weleet;

public class Le389diff {
    public static char findTheDifference(String s, String t) {

//       int cum = 0 ;
//       int tum = 0 ;
//
//       for (int i = 0 ; i < s.length();i++){
//           cum = cum + s.charAt(i);
//       }
//
//       for (int i = 0 ; i < t.length();i++){
//           tum = tum + t.charAt(i);
//       }
//
//       int  x =  tum-cum ;
//       char c = (char) x;
//       return  c;

        int sumS = 0, sumT = 0;
        for (char c : s.toCharArray()) {
            sumS += c;
        }

        for (char d : t.toCharArray()) {
            sumT += d;
        }

        return (char) (sumT - sumS);

//        if (t.length()==1){
//            return t.charAt(0);
//        }
//
//        int cum = 0 ;
//        int tum = 0 ;
//
//        for (int i = 0 ; i < s.length();i++){
//            cum = cum + s.charAt(i);
//            tum = tum + t.charAt(i);
//            if(i == s.length()-1){
//                tum = tum + t.charAt(i+1);
//            }
//        }
//
//
//        int  x =  tum-cum ;
//        char c = (char) x;
//        return  c;
    }
    public static void main(String[] args) {
//       String  s = "", t = "y"  ;

       String s = "abcd", t = "abcde" ;
        System.out.println(findTheDifference(s,t));
    }
}
