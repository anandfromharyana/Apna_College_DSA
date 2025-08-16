package Le.L29Greedy;

import java.util.Arrays;
import java.util.Comparator;
//
//static void Job{
//public Job(int x ){
//
//}
//    }
public class jobsequence {


    public static void main(String[] args) {
         int jobinfo[][] = {
                 {4,20},

                 {4,30},
                 {1,10},
                 {1,40},
                 {2,30},
                 {2,40},
                 {2,50},
                 {1,30}
         };

         int profit = 0 ;
         Arrays.sort(jobinfo, Comparator.comparing(e->e[0]));
        System.out.println(Arrays.deepToString(jobinfo));

        System.out.print(" ");
          for (int i = 0 ; i <jobinfo.length ; i++){
              int count = jobinfo[i][0];
              int temp = jobinfo[i][1];

             while (count == jobinfo[i][0]  ){
//                 System.out.print ("["+i+",      ");
                 if (temp<jobinfo[i][1]){
                     temp = jobinfo[i][1] ;

                 }

                 if (i == jobinfo.length-1){
                     break;
                 }else {
                     i++;
                 }


             }
             if (count!=jobinfo[i][0]  ){
                 i--;
             }



             profit = profit+temp;
         }

        System.out.println();
        System.out.println(profit);


    }
}
