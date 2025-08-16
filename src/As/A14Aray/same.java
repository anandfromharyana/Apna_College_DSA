package As.A14Aray;
//   Given an integer array nums, return true if any value appears at least twice in the
//   array, and return false if every element is distinct.

public class same {

    public  static boolean same(int [] aray)  {
        boolean x = false ;

        for (int i = 0 ; i <= aray.length -1 ; i++){

            for (int j = i+1 ; j <= aray.length-1 ; j++){

                if (aray[i] == aray[j]){
                    x = true;
                    return x ;
                }

            }

        }


        return x ;
    }


    public static void main(String[] args) {

        int nums [] = {1,4,3,1};
        int nums2 [] = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        int nums3 [] = {1, 2, 3, 4};

        boolean x = same(nums) ;
        boolean y = same(nums2) ;
        boolean z = same(nums3) ;
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);


    }
}
