package leet.weleet;
  public class Le217duplicacy {

          public static boolean containsDuplicate(int[] nums) {
              int l = nums.length ;
              for (int i = 0 ; i < l; i++) {

                  for (int j = i +1 ; j < l ; j++){
                      if(nums[i] == nums[j] ){
                          return true ;
                      }

                  }
              }

              return false ;

          }

      public static void main(String[] args) {
              int numss[] = {2, 5, 8, 9, 4, 6, 5} ;
          System.out.println(containsDuplicate(numss));
      }
  }

