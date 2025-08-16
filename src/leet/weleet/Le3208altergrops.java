package leet.weleet;

import java.util.LinkedList;
import java.util.Queue;

public class Le3208altergrops {

    public static int numberOfAlternatingGroups(int[] colors, int k) {

        int ans = 0 ;

        int n = colors.length;

        LinkedList<Integer> linkedList = new LinkedList<>();



        return ans ;
    }

    public static void main(String[] args) {

        int colors[] = {0, 1, 0, 1, 0};
        int k = 3 ;
        System.out.println(numberOfAlternatingGroups(colors,k));
    }
}
