package leet.weleet;

public class Le1974typewriter {

    public static int minTimeToType(String word) {

        char curr = 'a';

        int time = 0 ;
        for (int i = 0 ; i < word.length() ; i++){
            char c = word.charAt(i);

            if (curr == c ){
                time++;
            }

            if ( c!= curr){
                int x =  curr - c ;
                if (x < 0 ){
                    x = -x ;
                }
                 if (x > 13){
                    x = 26-x  ;
                }
                time = time+x;
                curr = c  ;
               // System.out.println(curr);
                time++;
            }



        }



        return time ;
    }

    public static void main(String[] args) {
        String word = "bza" ;

        System.out.println(minTimeToType(word));
    }
}
