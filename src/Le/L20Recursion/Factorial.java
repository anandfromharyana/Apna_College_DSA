package Le.L20Recursion;

public class Factorial {
    public static int fact(int n){
        if (n==0){
            return 1 ;
        }
        return n*fact(n-1);
    }
    public static void main(String[] args) {
         int f = fact(500);
        System.out.println(f);
    }
}
