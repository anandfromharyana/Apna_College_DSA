package leet.weleet;

public class le2516letright {
    public static int takechar(String s , int k ){

        int ans = 0 ;

        int len = s.length()    ;
        int aount = 0 ;
        int bount = 0 ;
        int count = 0 ;

        for (int i = 0 ; i < len ; i++){
            int x = s.charAt(i);

           if (x == 'a'){
               aount++;
           }if (x == 'b'){
               bount++;
           }if (x == 'c'){
              count++;
           }
            if ( aount >= k && bount >= k && count >= k){
               ans = i ;
                break;
           }
        }

        if (ans == 0 ){
            return -1 ;
        }

         aount = 0 ;
         bount = 0 ;
         count = 0 ;
         int bb = 0 ;
        for (int i = len-1 ; i>=0; i--){
            int x = s.charAt(i);

            if (x == 'a'){
                aount++;
            }if (x == 'b'){
                bount++;
            }if (x == 'c'){
                count++;
            }
             bb++;
            if ( aount >= k && bount >= k && count >= k){
                ans = Math.min(bb,ans) ;
                break;
            }
        }


        return ans ;
    }
    public static void main(String[] args) {
          String  s = "aabaaaacaabc";
          int k = 2 ;
        System.out.println(takechar(s,k));
    }
}
