package Practice.Blind;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class blind {

    public static boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }


    public static int calPoints(String[] operations) {

        ArrayList<Integer> arr = new ArrayList<>();

        for(int i = 0 ; i< operations.length ; i++){
            int score = 0 ;
            if (isInteger(operations[i])){
                score = Integer.parseInt(operations[i]);
                arr.add(score);
                continue;
            }

            if(operations[i].equals("+")){
                int l = arr.size();
                score = arr.get(l-1)  + arr.get(l-2);
                 arr.add(score);
                continue;

            }
            if (operations[i].equals("C")){
                arr.remove(arr.size()-1);
                continue;
            }

            if (operations[i].equals("D")){
                int l = arr.size();
                score = arr.get(l-1)  + arr.get(l-1);
                arr.add(score);
            }
        }
        int result = 0 ;
        int si = arr.size() ;
        for(int i = 0 ; i < si ; i++){
            result = result+arr.get(i);
        }

        return result ;
    }
    public static void main(String[] args) {
//        String[] opr = {"5", "2", "C", "D", "+",} ;
        String[] opr = {"5", "-2", "4", "C", "D", "9", "+", "+"} ;

        int cc = calPoints(opr);
        System.out.println(cc);

    }
}
