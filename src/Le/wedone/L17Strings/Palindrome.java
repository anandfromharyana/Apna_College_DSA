package Le.wedone.L17Strings;

public class Palindrome {  // it means the word is same or not if we read it from end side!
    public static void main(String[] args) {
        String ab = "racecar";
        String answer = "palindrome";
        String ac = "mamamam";
        String a = "mOOm";
        int l = a.length()-1 ;
        int i = 0 ;

        while (i <= l/2 ){
            if (a.charAt(i)!= a.charAt(l-i)){
//                System.out.println(i);
                answer = "not palindrome";
                break;

            }
            i++;

        }
           System.out.println(answer);


    }
}
