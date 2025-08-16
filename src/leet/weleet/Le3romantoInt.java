package leet.weleet;

public class Le3romantoInt {


    public static int romanToInt(String s) {
        int sum = 0 ;

        for (int i = 0 ; i < s.length() ; i++){
            char c = s.charAt(i);

            if(c == 'I') {
                sum = sum+1 ;
            } else if (c == 'V') {
                sum = sum+5 ;
            } else if (c == 'X') {
                sum = sum+10 ;
            } else if (c == 'L') {
                sum = sum +50 ;
            } else if (c == 'C') {
                sum = sum +100;
            } else if (c == 'D') {
                sum = sum + 500 ;
            } else if (c == 'M') {
                sum = sum + 1000;
            }
            
        }
        return sum ;
        
    }

    public static void main(String[] args) {
        String s = "MCMXCIV";

        System.out.println(romanToInt(s));
    }
}
