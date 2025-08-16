package As.A20recursion;

public class Substrings{

    public static void stri(String str , int i , int j){

        if (str.charAt(i) == str.charAt(j)){
            System.out.println(str.substring(i,j+1));
        }
        j= j+1 ;
        if (j== str.length()){
            i = i+1 ;
            j = i ;
        }

        if (i== str.length()){
            return;
        }
        stri(str,i,j);
    }

    public static void main(String[] args) {
        String str = "aba" ;
        stri(str,0,0);


    }
}

















































//
//{
//
//    public static void subs(String str ,int i , int j ){
//
//        System.out.println(str.substring(i,j));
//
//
//    }
//
//
//    public static void main(String[] args) {
//        String str = "AnandVerma" ;
//        String str1 = "abcd" ;
//
//        PrintSubstrings ps = new PrintSubstrings() ;
//        ps.printSubstrings(str1,0,str1.length());
//
//    }
//}
//
// class PrintSubstrings {
//
//    public static void printSubstrings(String str, int start, int end) {
//        if (start == end) {
//            System.out.println(str.substring(start)); // Print substring of length 1
//            return;
//        }
//
//        // Print current substring
//        System.out.println(str.substring(start, end));
//
//        // Recursively print substrings starting from the next character
//        printSubstrings(str, start + 1, end);
//
//        // Recursively print substrings ending at the previous character
//        printSubstrings(str, start, end - 1);
//    }
//
//
//}
