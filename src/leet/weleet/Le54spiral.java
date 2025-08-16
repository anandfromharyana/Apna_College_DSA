package leet.weleet;

import java.util.ArrayList;
import java.util.List;

public class Le54spiral {

        public static List<Integer> spiralOrder(int[][] matrix) {
             List<Integer> aa = new ArrayList<>();

             int count = 0;

             int re = matrix.length ;              // row end
             int ce = matrix[0].length;            // column end
             int done = re * ce ;
             int rs = 0 ;                      // row start
             int cs = 0 ;                     // column start
             while (count < done){


                 for (int i = rs , j  = cs ; j < ce  ; j ++){
                      aa.add(matrix[i][j]);
                     count++;
                     if (count == done){
                         return aa;
                     }
                 }
                  ce = ce-1 ;

                 for (int i = rs+1 , j  = ce  ; i < re-1  ; i++){
                      aa.add(matrix[i][j]);
                     count++;
                     if (count == done){
                         return aa;
                     }
                 }
                  re = re-1;
                 for (int i = re , j  = ce ; j > cs-1 ; j--){
                      ;
                     aa.add(matrix[i][j]);
                     count++;
                     if (count == done){
                         return aa;
                     }
                 }

                 for (int i = re-1 , j  = cs  ; i > rs  ; i--){

                     aa.add(matrix[i][j]);
                     count++;
                     if (count == done){
                         return aa;
                     }
                 }

                 rs++;
                 cs++;

             }

             return aa;
        }

    public static void main(String[] args) {
       int [][] matrix =
               {
                           {1,2,3,4,5,6,7,8,9},
                       {11,12,13,14,15,16,17,18,19},
                       {21,22,23,24,25,26,27,28,29},
                       {31,32,33,34,35,36,37,38,39},
                       {41,42,43,44,45,46,47,48,49},
                       {51,52,53,54,55,56,57,58,59},


               };

        System.out.println(spiralOrder(matrix));
    }
}

//             for (int i = 0 ; i < matrix.length ; i++){
//
//                 for (int j = 0; j < matrix[0].length; j++) {
//                     aa.add(matrix[i][j]);
//
//                 }
//             }
