package leet.weleet;

public class Le35searchinsert  {

    public static int searchInsert(int[] nums, int target) {
        int indx = 0 ;
        boolean x = false ;

        for (int i = 0 ; i < nums.length ; i++){
            if (nums[i] == target){
                indx = i ;
                x = true ;
                break;
            }
            if (nums[i] > target){
                indx =  i ;
                x = true ;
                break;
            }

            if (x == false){
                return nums.length+1;
            }
             
        }

        return indx ;

    }
    public static void main(String[] args) {
//        int  nums[] = {1, 3, 5, 6}  ;int target = 4  ;
//        int  nums[] = {1,3,5,6}  ;int target = 7 ;
//        int  nums[] = {1}  ;int target = 0;

        int  nums[] = {0,1,2,3,4,5,6,7,8,9,10}  ;int target = 3;
        System.out.println(searchInsert(nums,target));
    }
}






// int dx = 0 ;
//
//          int check = nums.length;
//
//          for (int i = 0 ; i <nums.length;i++){
//
//              int t = check/2;
//              if (nums[t] == target){
//                  return t ;
//              }else if (nums[t] < target){
//                     check = (check+t)/2;
//                  System.out.println(check+"<");
//
//
//              }else if (nums[t] > target){
//                  check = (check - t)/2;
//                  System.out.println(check);
//                  dx = check;
//              }
//
//          }
//
//          return dx ;






//  int search =  0 ;
//        int insert = 0 ;
//
//        if (nums.length == 1 ){
//
//            if (target <= nums[0]  ){
//                return 0 ;
//            }else {
//                return 1 ;
//            }
//
//        }
//
//        for (int i = 0 ; i < nums.length ; i++){
//            if (target == nums[i] ){
//                search = i  ;
//                break;
//            }
//
//            if ( (i == nums.length-1 && search <= 0 )){
//                insert = nums.length ;
//                break;
//            }
//
//            if (target < nums[i] ){
//                insert = i  ;
//                break;
//            }
//        }
//
//        return  Integer.max(search,insert) ;