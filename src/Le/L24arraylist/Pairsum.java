package Le.L24arraylist;

import java.util.ArrayList;

public class Pairsum {
//    public static void pair(ArrayList<Integer> list , int target){
//        for (int i = 0 ; i < list.size() ; i++){
//            for (int j = i+1; j < list.size();j++){
//                if (target == list.get(i)+list.get(j)){
//                    System.out.println(list.get(i)+" "+list.get(j));
//                }
//            }
//        }
//
//    }


    public static void pair(ArrayList<Integer>list,int target){
        // it prints only one soultion
        int li = 0 ;
        int ri = list.size() -1 ;

        int en = list.size() -1 ;
        int counter = 0 ;

        for (int i = 0 ; i < en; i++ ){
            int x = list.get(li);
            int y = list.get(ri);

//            counter++;
//            System.out.println(counter);
            if (x+y == target ){
                System.out.println(x+ " "+y);
//                return;
            }else if (x+y > target){
                ri--;
            }else {
                li++ ;
            }

        }


    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int target = 10 ;
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

//        list.sort(list);  how to sort ????? in built function
        pair(list,target);


    }

}


