package Le.L29Greedy;

import java.util.Arrays;
import java.util.Collections;

public class indiancoin {
    public static void main(String[] args) {
        Integer coins[] = {1,2,5,10,20,50,100,500,1000,2000};
        Arrays.sort(coins , Collections.reverseOrder());


        int notes = 0 ;
        int value =  555555 ;
        int i = 0 ;

        while (value!=0){
            if (value  >= coins[i]){
                value = value-coins[i];
                System.out.println(coins[i]);
                notes++;
            } else {
                i++;
            }
        }





        System.out.println(notes);



    }
}
