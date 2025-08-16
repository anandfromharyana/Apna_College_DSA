package leet.weleet;

import java.util.HashSet;

public class Le781rabbit {

    public static int numRabbits(int[] answers) {


        HashSet<Integer> hs = new HashSet<>();

        for (int i = 0; i < answers.length; i++) {
            hs.add(answers[i]+1);
        }

        int min = 0 ;
        for(Integer k : hs ){
            min = min + k  ;
        }

        return min ;
    }

    public static void main(String[] args) {

    }
}
