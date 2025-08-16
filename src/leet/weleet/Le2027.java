package leet.weleet;

public class Le2027 {

    public static int minimumMoves(String s) {
        int move = 0 ;

        for(int i = 0; i < s.length()-2;i++){
            char a = s.charAt(i);
            char b = s.charAt(i+1);
            char c = s.charAt(i+2);


            if (a=='X'){
                i = i +2;
                move++;
            }
        }
        return move;
    }

    public static void main(String[] args) {
        String s = "XXX" ;
        System.out.println(minimumMoves(s));
    }
}
