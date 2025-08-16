package leet.weleet;

public class Le2560 {
    public static int minCapability(int[] nums, int k) {

        int ans = 0 ;


        for (int i = 0; i < nums.length; i++) {

            int count = 0 ;
            for (int j = i; count < k; j = j+2) {
                System.out.print(nums[j]+" ");

                count++;
            }
            System.out.println();
            
        }
        
        return ans ;
    }

    public static void main(String[] args) {

        int nums[] = {2,3,5,9}, k = 2;
        System.out.println(minCapability(nums,k));
    }
}
