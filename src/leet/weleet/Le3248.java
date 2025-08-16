package leet.weleet;

import java.util.ArrayList;
import java.util.List;

public class Le3248 {
    public static int finalPositionOfSnake(int n,  List<String> commands) {

        int i = 0 ;
        int j = 0 ;

        for (int a = 0 ; a < commands.size();a++){
            char c = commands.get(a).charAt(0);

            switch (c){
                case 'U' -> i--;
                case 'D' -> i++;
                case 'L' -> j--;
                case 'R' -> j++;
            }

//            if (commands.get(a).charAt(0) == 'U'){
//              i--;
//            }else if (commands.get(a).charAt(0) == 'D'){
//                i++;
//            }else if (commands.get(a).charAt(0) == 'L'){
//               j--;
//            }else if (commands.get(a).charAt(0) == 'R'){
//               j++;
//            }
        }

//
//        for (int u = 0 ; u < commands.size() ; u++ ){
////        System.out.println(i+" "+j+" "+u);
//           if (  commands.get(u).equals("UP")  )  {
//               i -- ;
//           }
//
//           if   (  commands.get(u).equals("DOWN")  )  {
//               i ++ ;
//           }
//
//           if (  commands.get(u).equals("RIGHT")  )  {
//               j ++ ;
//           }
//
//           if (  commands.get(u).equals("LEFT")  )  {
//               j -- ;
//           }
//        }
//        System.out.println(i+" "+j);

        int ans = (i * n) + j ;

        return ans ;
    }

    public static void main(String[] args) {
        int n = 2;
        List<String> command = new ArrayList<>();
        command.add("RIGHT");
        command.add("DOWN");
//        command.add("LEFT");
//        command.add("UP");
          int x = 'a';
        System.out.println(x);
       // System.out.println(finalPositionOfSnake(n,command));
    }
}
