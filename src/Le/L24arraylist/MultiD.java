package Le.L24arraylist;

import java.util.ArrayList;

public class MultiD {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> twod = new ArrayList<>() ;
        ArrayList<Integer> li = new ArrayList<>();
        ArrayList<Integer> di = new ArrayList<>();

        for (int i = 0 ; i < 6 ; i++){
            if (i%2==0){
                li.add(i);
            }else {
                di.add(i);
            }
        }
        twod.add(li);
        twod.add(di);
        System.out.println(twod);

        for (int i = 0 ; i <twod.size();i++){
            ArrayList<Integer> temp = twod.get(i);
            for (int j = 0 ; j < temp.size();j++){
                System.out.print(temp.get(j)+" ");
            }
            System.out.println();
        }
        System.out.println();

    }
}
