package leet.weleet;

import java.util.HashMap;
import java.util.TreeMap;

public class Le2160splitss {

    public static int minimumSum(int num) {

        int temp[] = new int[4];

        temp[0]= num%10 ;
        num = num/10 ;
        temp[1]= num % 10 ;
        num = num/10 ;
        temp[2] = num % 10 ;
        num = num/10 ;
        temp[3] = num ;

        for (int i = 0 ; i < 3 ; i++){

            if (temp[i] > temp[i+1]){
                int swap = temp[i+1] ;
                temp[i+1]  = temp[i];
                temp[i] = swap ;
            }

        }
        for (int i = 0 ; i < 2 ; i++){

            if (temp[i] > temp[i+1]){
                int swap = temp[i+1] ;
                temp[i+1]  = temp[i];
                temp[i] = swap ;
            }

        }
        int ans = temp[1]*10 + temp[1]*10 + temp[2]+temp[3];

        return  ans;
    }


    public static void main(String[] args) {

        System.out.println(minimumSum(2436));
    }
}
