package leet.weleet;

public class Le168clol {
    public static String convertToTitle(int columnNumber) {

        if (columnNumber <= 26){
            char temp = (char)  (columnNumber+64);
             return temp+"";
        }

        int b = columnNumber % 26 ;
        int a = columnNumber / 26 ;
        char x = (char)(a+64);
        char y = (char)(b+64);

        return x+""+y;
    }

    public static void main(String[] args) {
        System.out.println(convertToTitle(1));
    }
}
