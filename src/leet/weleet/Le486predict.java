package leet.weleet;
import java.util.ArrayList;

public class Le486predict {

//    static int  count = 0 ;
    public static boolean result (ArrayList<Integer> nums ,  int ps1 , int ps2){

//        System.out.println(count);
//        count++;
        if ( nums.isEmpty()){
            if (ps1 >= ps2){
                return true ;
            }else {
                return false ;
            }

        }

        if (nums.get(0) >= nums.get(nums.size() -1 )){
            ps1 = ps1 + nums.get(0);
            nums.remove(0);
        }else {
            ps1 = ps1 + nums.get(nums.size() -1 );
            nums.remove(nums.size()-1);
        }

        if (!nums.isEmpty()){
            if (nums.get(0) >= nums.get(nums.size()-1)){
                ps2 = ps2 + nums.get(0) ;
                nums.remove(0);
            }else {
                ps2 = ps2 + nums.get(nums.size()-1) ;
                nums.remove(nums.size()-1);
            }

        }


        return result(nums,ps1,ps2);
    }

    public static boolean predictTheWinner(int[] nums) {
        boolean x = false ;

        ArrayList<Integer> aa = new ArrayList<>();
        for (int i = 0 ; i < nums.length; i++){
            aa.add(nums[i]);
        }

//        int ps1 = 0 ;
//        int pas2 = 0 ;
//        while ( !aa.isEmpty()){
//            int c = aa.indexOf(03) ;
//            System.out.println(c );
//            aa.remove(0);
//        }
//
//        return x ;
        boolean y = result(aa,0,0 );
        return y ;
    }
    public static void main(String[] args) {
        int nums[] = {1,5,233,7 };
        System.out.println(predictTheWinner(nums));
    }
}
