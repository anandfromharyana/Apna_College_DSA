package As.A24arraylist;

import java.util.ArrayList;

public class monotonic {

    public static boolean monocheck(ArrayList<Integer> nums ){

        if (nums.get(0) > nums.get(1) ){
            for (int i = 0 ; i < nums.size()-1 ; i++){
                if (nums.get(i) < nums.get(i+1)){
                    return false ;
                }
            }
        }else if (nums.get(0) < nums.get(1)){
            for (int i = 0 ; i <nums.size()-1 ; i++){
                if (nums.get(i) > nums.get(i+1)){
                    return false ;
                }
            }
        }


        return true ;
    }
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(1);
        nums.add(1);
        nums.add(2);


//        nums.add(23);
//        nums.add(32);
//        nums.add(42);
//        nums.add(51);
//        nums.add(61);
//        nums.add(71);
//        nums.add(100);
//        System.out.println(nums.get(0) >= nums.get(1) );
        System.out.println(monocheck(nums));
        boolean x = false ;
        boolean y = false ;
//        System.out.println(x != y);
    }
}
