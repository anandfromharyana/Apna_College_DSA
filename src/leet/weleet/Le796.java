package leet.weleet;

public class Le796 {
    public static boolean rotateString(String s, String goal) {

        s = s+s;

         if (s.contains(goal)){
             return true ;
         }
        return false ;
    }
    public static void main(String[] args) {
       String s = "abcde", goal = "cdeab" ;
        System.out.println(rotateString(s,goal));
    }
}
