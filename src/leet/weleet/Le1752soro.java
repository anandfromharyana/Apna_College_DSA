package leet.weleet;

public class Le1752soro {


    public static boolean check(int[] nums) {


        int l = nums.length ;

        int piv = l ;
        for(int i = 0 ; i <l -1; i ++){
            if(nums[i] > nums[i+1]){

                piv = i ;
                break ;
            }
        }
        System.out.println(piv);

        for (int i = piv+1 ; i < l ; i++  ){
            if (nums[i] >nums[i+1]){
                return false ;
            }
        }
        return true ;
    }

    public static void main(String[] args) {

        int nums[] = {3,4,5,1,2};
        System.out.println(check(nums));
    }
}
