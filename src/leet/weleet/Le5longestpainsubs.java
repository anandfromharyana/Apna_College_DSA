package leet.weleet;

public class Le5longestpainsubs {

//    public static boolean checkpal(String s ){
//
//
//
//        StringBuilder str = new StringBuilder(s);
//        if (s.equals(str.reverse().toString()))
//
//        return true ;
//    }

    public static String longestPalindrome(String s) {


        String maxpal = "";
        for (int i = 0 ; i <s.length();i++){

            for (int j = i+1;j <=s.length();j++){

                StringBuilder temp = new StringBuilder(s.substring(i,j));

               String tt =  temp.reverse().toString();

                if (tt.equals(s.substring(i,j)) ){
                    if (tt.length()>maxpal.length()){
                        maxpal = tt ;
                    }
                }
            }

        }

        return maxpal;
    }
    public static void main(String[] args) {

        String s = "babad" ;
        System.out.println(longestPalindrome(s));
    }
}
