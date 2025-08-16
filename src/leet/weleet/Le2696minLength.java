package leet.weleet;

public class Le2696minLength {
    public static int minLength(String s) {




        return s.length() ;
    }

    public static void main(String[] args) {
        String s = "ABFCACDB" ;
        System.out.println(s.length());
        System.out.println(minLength(s));
    }
}



//
//String  a = "AB";
//String  b = "CD";
//
//StringBuilder S = new StringBuilder(s);
//         while (S.toString().contains(a) || S.toString().contains(b) ){
//
//int t ;
//             if (S.toString().contains(a) )  {
//t = S.indexOf(a) ;
//             }else t = S.indexOf(b);
//             S.delete(t,t+2);
//
//         }
//
//
//                 return S.length() ;