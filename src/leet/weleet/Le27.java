package leet.weleet;

public class Le27 {
    public static int removeElement(int[] nums, int val) {
        int count = 0 ;
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i]== val ){
                nums[i] = 51 ;
                count --;
            }
            count ++ ;
        }
        int[] tt = new int [count];
        int x = 0 ;

        for(int i = 0 ; i < nums.length ; i ++ ){
            if (nums[i] != 51 ){
                tt[x] = nums[i];
                x++;

            }
        }

        for (int i = 0 ; i < tt.length ; i++){
            nums[i] = tt[i] ;
        }

        for (int i = 0 ; i < nums.length ; i++){
            System.out.print(nums[i]+"-");
        }        System.out.println();
        nums = tt ;

        for (int i = 0 ; i < nums.length ; i++){
            System.out.print(nums[i]+"-");
        }        System.out.println();

        return count ;
    }
    public static void main(String[] args) {

        int nums[] = {0,1,2,2,3,0,4,2} ;

        for (int i = 0 ; i < nums.length ; i++){
            System.out.print(nums[i]+" ");
        }
        System.out.println();

        int x = removeElement(nums,2);
        System.out.println(x);
    }
}
