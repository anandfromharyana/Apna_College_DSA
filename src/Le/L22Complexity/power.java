package Le.L22Complexity;

public class power {

     public static int  pwerfn (int a , int n){
         if (n==0){
             return 1 ;
         }

         return a*pwerfn(a,n-1) ;
     }
    public static void main(String[] args) {
        System.out.println(pwerfn(3,31) -1 );
    }
}
