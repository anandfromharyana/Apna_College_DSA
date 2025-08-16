package Le.L29Greedy;

import java.util.Arrays;
import java.util.Comparator;

public class chainofpairs {
    public static void main(String[] args) {
        int pair[][] = {{5,24} , {39,60} , {5,28} , {27,40} , {50,90}};

        Arrays.sort(pair, Comparator.comparing(o-> o[1]));

        int chainlength = 1;
        int endchain = pair[0][1] ;

        for (int i = 0 ; i <pair.length;i++){


            if (pair[i][0] > endchain){
                chainlength++;
                endchain = pair[i][1];
            }

        }
        System.out.println(chainlength);




    }
}
