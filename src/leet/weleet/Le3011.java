package leet.weleet;

public class Le3011    {
    public static int countbit(int n ){

        int c = 0 ;

        c = n << 2 ;
        System.out.println(c);

        return c ;

    }
    public static boolean canSortArray(int[] nums) {
        boolean x = true ;

        for (int i = 0; i < nums.length -1 ; i++) {

            int a = nums[i];
            int b = nums[i];
            

        }

        return x ;
    }
    public static void main(String[] args) {
       int [] nums = {8,4,2,30,15} ;
        System.out.println(countbit(10));

        System.out.println(canSortArray(nums));



    }
}
