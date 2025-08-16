package leet.weleet;

public class Le1790 {

    public static boolean areAlmostEqual(String s1, String s2) {

        if (s1.equals(s2)) return true ;


        for (int  i = 0 ;  i < s1.length() ; i++){
           char x =  s1.charAt(i) ;
            for (int j = i+1; j < s1.length(); j++) {
                StringBuilder t1 = new StringBuilder(s1);
              char y =  s1.charAt(j) ;
              t1.replace(i,i+1,y+"");
                 t1.replace(j,j+1,x+"");
                if (s2.equals(t1.toString())) return true ;
            }

        }


        return false ;
    }


    public static void main(String[] args) {

        String  s1 = "kanb", s2 = "bank" ;
        System.out.println(areAlmostEqual(s1,s2));
    }
}
